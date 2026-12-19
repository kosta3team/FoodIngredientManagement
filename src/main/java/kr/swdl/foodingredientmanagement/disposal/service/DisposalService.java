package kr.swdl.foodingredientmanagement.disposal.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.disposal.repository.DisposalsRepository;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalAppInfoDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDetailDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HQDisposalListDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HQDisposalSummaryDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalListDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.exception.UpdateFailedException;
import kr.swdl.foodingredientmanagement.disposal.repository.DisposalAppInfosRepository;
import kr.swdl.foodingredientmanagement.ingredient.repository.IngredientRepository;
import kr.swdl.foodingredientmanagement.inventory.repository.InventoryRepository;
import kr.swdl.foodingredientmanagement.user.repository.UserRepository;
import kr.swdl.foodingredientmanagement.disposal.entity.DisposalAppInfos;
import kr.swdl.foodingredientmanagement.user.entity.Users;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalDetailVO;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalVO;
import kr.swdl.foodingredientmanagement.disposal.vo.HQDisposalListVO;
import kr.swdl.foodingredientmanagement.disposal.vo.StoreDisposalListVO;
import kr.swdl.foodingredientmanagement.ingredient.vo.IngredientVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderDetailVO;
import kr.swdl.foodingredientmanagement.disposal.service.ImageHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DisposalService {
    private final UserRepository jPAUserRepository;
    private final DisposalAppInfosRepository disposalAppInfosRepository;
    private final DisposalsRepository disposalsRepository;
    private final InventoryRepository inventoryRepository;
    private final IngredientRepository ingredientRepository;
    private final ImageHandler imageHandler;

    @Transactional
    public boolean addDisposal(Long orderDetailId, DisposalDTO disposalDTO) {
        Users reqUser = jPAUserRepository
                .findById(disposalDTO.getReqUserId()).orElseThrow();
        String status = "승인";
        if (!reqUser.getRole().equals("HQ")) {
            status = "요청";
        }
        // 특정 재고 아이디
        OrderDetailVO orderDetailVO = inventoryRepository.findById(orderDetailId);
        if (null == orderDetailVO) {
            throw new NotFoundException(ErrorDomain.ORDER_DETAIL);
        }

        IngredientVO ingredientVO = ingredientRepository.findIngredientById(orderDetailVO.getIngredientId());
        if (null == ingredientVO) {
            throw new NotFoundException(ErrorDomain.INGREDIENT);
        }
        DisposalVO disposalVO = DisposalVO.builder()
                .disposalUnit(disposalDTO.getDisposalUnit())
                .disposalReqAt(LocalDateTime.now())
                .reqUserId(disposalDTO.getReqUserId())
                .disposalStatus(status)
                .processingMethod(disposalDTO.getProcessingMethod())
                .disposalType(disposalDTO.getDisposalType())
                .disposalReason(disposalDTO.getDisposalReason())
                .disposalDetailReason(disposalDTO.getDisposalDetailReason())
                .disposalQuantity(orderDetailVO.getCurrentQuantity())
                .disposalPrice(ingredientVO.getSupplyPrice() * disposalDTO.getDisposalQuantity())
                .orderDetailId(orderDetailId)
                .build();

        disposalsRepository.addDisposal(disposalVO);
        inventoryRepository.updateCurrentQuantityById(orderDetailId, 0);

        if (status.equals("승인") && null != disposalVO.getDisposalId()) {
            disposalAppInfosRepository.save(DisposalAppInfos.builder()
                    .appUserId(disposalVO.getReqUserId())
                    .disposalId(disposalVO.getDisposalId()).build());
        }
        return true;
    }

    public boolean updateDisposal(Long disposalId, DisposalDTO disposalDTO) {
        return 1 == disposalsRepository.updateDisposal(DisposalVO.builder()
                .disposalId(disposalId)
                .disposalType(disposalDTO.getDisposalType())
                .disposalReason(disposalDTO.getDisposalReason())
                .disposalDetailReason(disposalDTO.getDisposalDetailReason()).build());
    }

    @Transactional
    public void approveDisposal(Long appUserId, Long disposalId, DisposalDTO disposalDTO) {
        // TODO : controller에서 appUserId의 롤 체크 이후, 관리자가 아니면 접근을 막는게 추가되어야 한다.
        int updated = disposalsRepository.approveDisposal(DisposalVO.builder()
                .disposalId(disposalId)
                .disposalAppAt(LocalDateTime.now())
                .disposalStatus(disposalDTO.getDisposalStatus())
                .rejectReason(disposalDTO.getRejectReason())
                .build());
        if (updated != 1) {
            throw new IllegalStateException("이미 처리되었거나 존재하지 않는 폐기 요청입니다.");
        }
        if ("승인".equals(disposalDTO.getDisposalStatus())) {
            disposalAppInfosRepository.save(DisposalAppInfos.builder()
                    .appUserId(appUserId)
                    .disposalId(disposalId)
                    .build());
        }
    }

    @Transactional
    public void deleteDisposal(Long disposalId) {

        DisposalVO disposalById = disposalsRepository.getDisposalById(disposalId);
        if (null == disposalById) {
            throw new NotFoundException(ErrorDomain.DISPOSAL);
        }

        if (0 == inventoryRepository.updateCurrentQuantityById(disposalById.getOrderDetailId(), disposalById.getDisposalQuantity())) {
            throw new NotFoundException(ErrorDomain.ORDER_DETAIL);
        }

        disposalsRepository.deleteDisposalById(disposalId);
    }

    public PageInfo<HQDisposalListDTO> getHqDisposals(HqDisposalSerachFilterDTO filterDTO, Long userId, int page, int size) {
        filterDTO.setStoreIds(disposalsRepository.getStoreIdsByHQId(userId));
        PageHelper.startPage(page, size);
        return new PageInfo<>(disposalsRepository.getHqDisposals(filterDTO)).convert(this::toHqDisposalListDTO);
    }

    public PageInfo<StoreDisposalListDTO> getStoreDisposals(StoreDisposalSerachFilterDTO filterDTO, Long storeId, int page, int size) {
        filterDTO.setStoreId(storeId);
        PageHelper.startPage(page, size);
        return new PageInfo<>(disposalsRepository.getStoreDisposals(filterDTO)).convert(this::toStoreDisposalListDTO);
    }

    public int countByTodayDisposed() {
        return disposalsRepository.getCountByTodayDisposed();
    }

    public int sumByTodayDisposedPrice() {
        return disposalsRepository.getSumByTodayDisposedPrice();
    }

    public int countNeedToConfirmByStoreId(Long storeId) {
        return disposalsRepository.getCountNeedToConfirmByStoreId(storeId);
    }

    public DisposalDetailDTO getDisposalDetailByDisposalId(Long disposalId) {
        DisposalDetailVO vo = disposalsRepository.getDisposalDetailByDisposalId(disposalId);
        if (vo == null) {
            throw new NotFoundException(ErrorDomain.DISPOSAL);
        }
        return toDisposalDetailDTO(vo);
    }

    @Transactional
    public void updateDisposalAppInfo(Long storeUserId, Long disposalId, DisposalAppInfoDTO disposalAppInfoDTO) {
        DisposalAppInfos disposalAppInfo = disposalAppInfosRepository.findByDisposalId(disposalId).orElseThrow(() ->
                new NotFoundException(ErrorDomain.DISPOSAL_APP_INFO)
        );
        disposalAppInfo.setCheckUserId(storeUserId);
        disposalAppInfo.setCheckAt(LocalDateTime.now());
        disposalAppInfo.setDisposalImg(imageHandler.saveImage(disposalAppInfoDTO.getDisposalImg()));
        if (1 != disposalsRepository.updateDisposalStatusToCompleted(disposalId)) {
            throw new UpdateFailedException(ErrorDomain.DISPOSAL);
        }
    }

    public int getCountNeedToUpdateAppInfoByStoreId(Long storeId) {
        return disposalsRepository.getCountNeedToUpdateAppInfoByStoreId(storeId);
    }

    public HQDisposalSummaryDTO getHqDisposalSummary(Long userId) {
        List<Long> storeIds = disposalsRepository.getStoreIdsByHQId(userId);
        return HQDisposalSummaryDTO.builder()
                .pendingDisposalCount(disposalsRepository.getCountPendingDisposalsByStoreIds(storeIds))
                .todayDisposalCount(disposalsRepository.getCountByTodayDisposedByStoreIds(storeIds))
                .todayDisposalPrice(disposalsRepository.getSumByTodayDisposedPriceByStoreIds(storeIds)).build();
    }

    private DisposalVO getDisposalById(Long disposalId) {
        return disposalsRepository.getDisposalById(disposalId);
    }

    private HQDisposalListDTO toHqDisposalListDTO(HQDisposalListVO vo) {
        return HQDisposalListDTO.builder()
                .disposalId(vo.getDisposalId())
                .disposalReqAt(vo.getDisposalReqAt())
                .storeName(vo.getStoreName())
                .ingredientName(vo.getIngredientName())
                .disposalQuantity(vo.getDisposalQuantity())
                .disposalPrice(vo.getDisposalPrice())
                .disposalType(vo.getDisposalType())
                .processingMethod(vo.getProcessingMethod())
                .disposalStatus(vo.getDisposalStatus())
                .checkAt(vo.getCheckAt()).build();
    }



    private StoreDisposalListDTO toStoreDisposalListDTO(StoreDisposalListVO vo) {
        return StoreDisposalListDTO.builder()
                .disposalId(vo.getDisposalId())
                .disposalReqAt(vo.getDisposalReqAt())
                .ingredientName(vo.getIngredientName())
                .disposalQuantity(vo.getDisposalQuantity())
                .disposalPrice(vo.getDisposalPrice())
                .disposalType(vo.getDisposalType())
                .processingMethod(vo.getProcessingMethod())
                .disposalStatus(vo.getDisposalStatus())
                .checkAt(vo.getCheckAt()).build();
    }

    private DisposalDetailDTO toDisposalDetailDTO(DisposalDetailVO vo) {

        return DisposalDetailDTO.builder()
                // 기본 정보
                .disposalId(vo.getDisposalId())
                .orderDetailId(vo.getOrderDetailId())
                .disposalUnit(vo.getDisposalUnit())
                .disposalStatus(vo.getDisposalStatus())
                // 폐기 정보
                .storeName(vo.getStoreName())
                .ingredientName(vo.getIngredientName())
                .processingMethod(vo.getProcessingMethod())
                .disposalQuantity(vo.getDisposalQuantity())
                .orderUnit(vo.getOrderUnit())
                // 폐기 요청 정보
                .disposalReqAt(vo.getDisposalReqAt())
                .reqUserId(vo.getReqUserId())
                .reqUserName(vo.getReqUserName())
                .reqUserRole(vo.getReqUserRole())
                // 폐기 승인 정보
                .disposalAppAt(vo.getDisposalAppAt())
                .appUserId(vo.getAppUserId())
                .appUserName(vo.getAppUserName())
                .appUserRole(vo.getAppUserRole())
                // 폐기 유형 및 사유
                .disposalType(vo.getDisposalType())
                .disposalReason(vo.getDisposalReason())
                .disposalDetailReason(vo.getDisposalDetailReason())
                .rejectReason(vo.getRejectReason())
                // 금액 정보
                .supplyPrice(vo.getSupplyPrice())
                .disposalPrice(vo.getDisposalPrice())
                // 폐기 확인 정보
                .disposalAppInfoId(vo.getDisposalAppInfoId())
                .checkAt(vo.getCheckAt())
                .checkUserId(vo.getCheckUserId())
                .checkUserName(vo.getCheckUserName())
                .checkUserRole(vo.getCheckUserRole())
                .disposalImg(imageHandler.getImage(vo.getDisposalImg()) ).build();
    }


}
