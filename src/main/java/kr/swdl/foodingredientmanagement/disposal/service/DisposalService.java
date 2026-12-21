package kr.swdl.foodingredientmanagement.disposal.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.disposal.repository.DisposalRepository;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalAppInfoDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDetailDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HQDisposalListDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HQDisposalSummaryDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalListDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposalappinfo.service.DisposalAppInfoService;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.exception.UpdateFailedException;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryBatchResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryDisposalRequestDTO;
import kr.swdl.foodingredientmanagement.security.dto.UserDTO;
import kr.swdl.foodingredientmanagement.inventory.service.InventoryService;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalDetailVO;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalVO;
import kr.swdl.foodingredientmanagement.disposal.vo.HQDisposalListVO;
import kr.swdl.foodingredientmanagement.disposal.vo.StoreDisposalListVO;
import kr.swdl.foodingredientmanagement.user.service.UserService;
import kr.swdl.foodingredientmanagement.util.ImageHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DisposalService {
    private final DisposalRepository disposalRepository;
    private final DisposalAppInfoService disposalAppInfoService;
    private final UserService userService;
    private final InventoryService inventoryService;
    private final ImageHandler imageHandler;

    @Transactional
    public boolean addDisposal(Long orderDetailId, DisposalDTO disposalDTO) {
        String status = "승인";
        if (!userService.getRole(disposalDTO.getReqUserId()).equals("HQ")) {
            status = "요청";
        }

        InventoryDTO inventoryInfo = inventoryService.getInventoryById(orderDetailId);
        DisposalVO disposalVO = DisposalVO.builder()
                .disposalUnit(disposalDTO.getDisposalUnit())
                .disposalReqAt(LocalDateTime.now())
                .reqUserId(disposalDTO.getReqUserId())
                .disposalStatus(status)
                .processingMethod(disposalDTO.getProcessingMethod())
                .disposalType(disposalDTO.getDisposalType())
                .disposalReason(disposalDTO.getDisposalReason())
                .disposalDetailReason(disposalDTO.getDisposalDetailReason())
                .disposalQuantity(disposalDTO.getDisposalQuantity())
                .disposalPrice(inventoryInfo.getSupplyPrice() * disposalDTO.getDisposalQuantity())
                .orderDetailId(orderDetailId)
                .build();

        disposalRepository.addDisposal(disposalVO);
        inventoryService.updateQuantity(orderDetailId, inventoryInfo.getCurrentQuantity() - disposalDTO.getDisposalQuantity());

        if (status.equals("승인") && null != disposalVO.getDisposalId()) {
            disposalAppInfoService.addDisposalAppInfo(disposalVO.getReqUserId(), disposalVO.getDisposalId());
        }
        return true;
    }

    @Transactional
    public void addStoreDisposal(UserDTO user, InventoryDisposalRequestDTO request) {
        if (!"STORE".equals(user.getRole()) || user.getStoreId() == null) {
            throw new IllegalArgumentException("직영점 직원만 폐기 요청할 수 있습니다.");
        }
        addDisposal(user.getStoreId(), user.getUserId(), request);
    }

    @Transactional
    public void addHqDisposal(UserDTO user, InventoryDisposalRequestDTO request) {
        if (!user.getRole().startsWith("HQ")) {
            throw new IllegalArgumentException("본사 직원만 폐기 등록할 수 있습니다.");
        }
        if (request.getStoreId() == null) {
            throw new IllegalArgumentException("직영점 정보가 없습니다.");
        }
        addDisposal(request.getStoreId(), user.getUserId(), request);
    }

    private void addDisposal(Long storeId, Long reqUserId, InventoryDisposalRequestDTO request) {
        InventoryBatchResponseDTO batch = inventoryService.getInventoryBatchList(storeId, request.getIngredientId()).stream()
                .filter(b -> b.getOrderDetailId().equals(request.getOrderDetailId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("폐기할 수 없는 입고 건입니다."));

        String detail = null;
        if ("직접 입력".equals(request.getDisposalReason())) {
            detail = request.getDisposalDetailReason() == null ? "" : request.getDisposalDetailReason().trim();
            if (detail.isEmpty()) {
                throw new IllegalArgumentException("직접 입력한 폐기 사유를 입력해주세요.");
            }
        }

        DisposalDTO disposal = DisposalDTO.builder()
                .reqUserId(reqUserId)
                .disposalUnit("통폐기")
                .disposalQuantity(batch.getCurrentQuantity())
                .processingMethod(request.getProcessingMethod())
                .disposalType(request.getDisposalType())
                .disposalReason(request.getDisposalReason())
                .disposalDetailReason(detail)
                .build();

        addDisposal(request.getOrderDetailId(), disposal);
    }

    public boolean updateDisposal(Long disposalId, DisposalDTO disposalDTO) {
        return 1 == disposalRepository.updateDisposal(DisposalVO.builder()
                .disposalId(disposalId)
                .disposalType(disposalDTO.getDisposalType())
                .disposalReason(disposalDTO.getDisposalReason())
                .disposalDetailReason(disposalDTO.getDisposalDetailReason()).build());
    }

    @Transactional
    public void approveDisposal(Long appUserId, Long disposalId, DisposalDTO disposalDTO) {
        int updated = disposalRepository.approveDisposal(DisposalVO.builder()
                .disposalId(disposalId)
                .disposalAppAt(LocalDateTime.now())
                .disposalStatus(disposalDTO.getDisposalStatus())
                .rejectReason(disposalDTO.getRejectReason())
                .build());
        if (updated != 1) {
            throw new IllegalStateException("이미 처리되었거나 존재하지 않는 폐기 요청입니다.");
        }
        if ("승인".equals(disposalDTO.getDisposalStatus())) {
            disposalAppInfoService.addDisposalAppInfo(appUserId,disposalId);
        }
    }

    @Transactional
    public void deleteDisposal(Long disposalId) {
        DisposalVO disposalVO = disposalRepository.getDisposalById(disposalId);
        if (null == disposalVO) {
            throw new NotFoundException(ErrorDomain.DISPOSAL);
        }
        InventoryDTO inventoryInfo = inventoryService.getInventoryById(disposalVO.getOrderDetailId());
        inventoryService.updateQuantity(disposalVO.getOrderDetailId(), inventoryInfo.getCurrentQuantity() + disposalVO.getDisposalQuantity());
        disposalRepository.deleteDisposalById(disposalId);
    }

    public PageInfo<HQDisposalListDTO> getHqDisposals(HqDisposalSerachFilterDTO filterDTO, Long userId, int page, int size) {
        filterDTO.setStoreIds(disposalRepository.getStoreIdsByHQId(userId));
        PageHelper.startPage(page, size);
        return new PageInfo<>(disposalRepository.getHqDisposals(filterDTO)).convert(this::toHqDisposalListDTO);
    }

    public PageInfo<StoreDisposalListDTO> getStoreDisposals(StoreDisposalSerachFilterDTO filterDTO, Long storeId, int page, int size) {
        filterDTO.setStoreId(storeId);
        PageHelper.startPage(page, size);
        return new PageInfo<>(disposalRepository.getStoreDisposals(filterDTO)).convert(this::toStoreDisposalListDTO);
    }

    public int countByTodayDisposed() {
        return disposalRepository.getCountByTodayDisposed();
    }

    public int sumByTodayDisposedPrice() {
        return disposalRepository.getSumByTodayDisposedPrice();
    }

    public int countNeedToConfirmByStoreId(Long storeId) {
        return disposalRepository.getCountNeedToConfirmByStoreId(storeId);
    }

    public DisposalDetailDTO getDisposalDetailByDisposalId(Long disposalId) {
        DisposalDetailVO vo = disposalRepository.getDisposalDetailByDisposalId(disposalId);
        if (vo == null) {
            throw new NotFoundException(ErrorDomain.DISPOSAL);
        }
        return toDisposalDetailDTO(vo);
    }

    @Transactional
    public void updateDisposalAppInfo(Long storeUserId, Long disposalId, DisposalAppInfoDTO disposalAppInfoDTO) {
        disposalAppInfoService.updateDisposalAppInfo(
                disposalId,
                storeUserId,
                LocalDateTime.now(),
                imageHandler.saveImage(disposalAppInfoDTO.getDisposalImg()));
        if (1 != disposalRepository.updateDisposalStatusToCompleted(disposalId)) {
            throw new UpdateFailedException(ErrorDomain.DISPOSAL);
        }
    }

    public int getCountNeedToUpdateAppInfoByStoreId(Long storeId) {
        return disposalRepository.getCountNeedToUpdateAppInfoByStoreId(storeId);
    }

    public HQDisposalSummaryDTO getHqDisposalSummary(Long userId) {
        List<Long> storeIds = disposalRepository.getStoreIdsByHQId(userId);
        return HQDisposalSummaryDTO.builder()
                .pendingDisposalCount(disposalRepository.getCountPendingDisposalsByStoreIds(storeIds))
                .todayDisposalCount(disposalRepository.getCountByTodayDisposedByStoreIds(storeIds))
                .todayDisposalPrice(disposalRepository.getSumByTodayDisposedPriceByStoreIds(storeIds)).build();
    }

    private DisposalVO getDisposalById(Long disposalId) {
        return disposalRepository.getDisposalById(disposalId);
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
