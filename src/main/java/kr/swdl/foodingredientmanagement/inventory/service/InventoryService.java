package kr.swdl.foodingredientmanagement.inventory.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryUsageResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryUsageResponseDTO;
import kr.swdl.foodingredientmanagement.disposal.service.DisposalService;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryBatchResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryDisposalRequestDTO;
import kr.swdl.foodingredientmanagement.security.dto.UserDTO;
import kr.swdl.foodingredientmanagement.disposalcategory.repository.DisposalCategoryRepository;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryBatchVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryListVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryOrderVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryUsageListVO;
import kr.swdl.foodingredientmanagement.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final DisposalCategoryRepository disposalCategoryRepository;
    private final DisposalService disposalService;

    // 본사 전체 재고 목록 조회
    public List<InventoryListVO> getInventoryList() {
        return inventoryRepository.getInventoryList(null, null, null, null, null, null);
    }

    // 본사 재고 목록 조회 (식재료명, 직영점명, 입고일시, 사용기한)
    public List<InventoryListVO> getInventoryList(String ingredientName,
                                                  String storeName,
                                                  LocalDate storeStartDate,
                                                  LocalDate storeEndDate,
                                                  LocalDate manageStartDate,
                                                  LocalDate manageEndDate) {
        // 직영점명 앞뒤 공백 제거, 빈 값이면 조건 제외
        ingredientName = trimToNull(ingredientName);
        storeName = trimToNull(storeName);

        return inventoryRepository.getInventoryList(ingredientName, storeName,
                storeStartDate, storeEndDate, manageStartDate, manageEndDate);
    }

    private String trimToNull(String value) {
        if (value == null) return null;
        value = value.trim();
        return value.isEmpty() ? null : value; }

    // 직영점 재고 목록 조회 (분류, 식재료명 필터)
    public List<InventoryListVO> getStoreInventoryList(Long storeId,
                                                       String subCategoryName,
                                                       String  ingredientName) {
        return inventoryRepository.getStoreInventoryList(storeId, subCategoryName, ingredientName);
    }

    // 특정 직영점의 특정 재고 상세 조회
    public InventoryListVO getInventoryDetail(Long storeId, Long ingredientId) {
        return inventoryRepository.getInventoryDetail(storeId, ingredientId);
    }

    // 재고 입고 정보 조회
    public InventoryOrderVO getInventoryOrder(Long orderDetailId) {
        return inventoryRepository.getInventoryOrder(orderDetailId);
    }

    // 재고 사용 이력 조회
    public List<InventoryUsageListVO> getInventoryUsageList(Long storeId, Long ingredientId) {
        return inventoryRepository.getInventoryUsageList(storeId, ingredientId);
    }



    private static final int PAGE_SIZE = 10;   // 한 페이지당 10개

    // 본사 재고 목록 (화면용, 페이징)
    public PageInfo<HQInventoryListResponseDTO> getHqInventoryList(HQInventorySearchRequestDTO request, int page) {
        PageHelper.startPage(page, PAGE_SIZE);
        List<InventoryListVO> list = getInventoryList(
                request.getIngredientName(),
                request.getStoreName(),
                request.getStoreStartDate(),
                request.getStoreEndDate(),
                request.getManageStartDate(),
                request.getManageEndDate());

        return new PageInfo<>(list).convert(this::toHqInventoryListResponse);
    }






    private HQInventoryListResponseDTO toHqInventoryListResponse(InventoryListVO dto) {
        return HQInventoryListResponseDTO.builder()
                .storeName(dto.getStoreName())
                .ingredientName(dto.getIngredientName())
                .storageType(dto.getStorageType())
                .currentQuantity(dto.getCurrentQuantity())
                .orderUnit(dto.getOrderUnit())
                .storeAt(dto.getStoreAt())
                .consumptionAt(dto.getConsumptionAt())
                .userName(dto.getUserName())
                .storeId(dto.getStoreId())
                .ingredientId(dto.getIngredientId())
                .orderDetailId(dto.getOrderDetailId())
                .build();
    }

    // 본사 재고 상세 (화면)
    public HQInventoryDetailResponseDTO getHqInventoryDetail(Long storeId, Long ingredientId, Long orderDetailId) {
        InventoryListVO detail = getInventoryDetail(storeId, ingredientId);
        if (detail == null) return null;   // 없는 직영점/식재료
        InventoryOrderVO latest = getInventoryOrder(orderDetailId);

        List<HQInventoryUsageResponseDTO> usageList =
                getInventoryUsageList(storeId, ingredientId).stream()
                        .map(u -> HQInventoryUsageResponseDTO.builder()
                                .consumptionAt(u.getConsumptionAt())
                                .managementStartAt(u.getManagementStartAt())
                                .usageQuantity(u.getUsageQuantity())
                                .orderUnit(u.getOrderUnit())
                                .build())
                        .toList();

        return HQInventoryDetailResponseDTO.builder()
                // 기본 정보
                .storeName(detail.getStoreName())
                .ingredientName(detail.getIngredientName())
                .currentQuantity(detail.getCurrentQuantity())
                .orderUnit(detail.getOrderUnit())
                .capacity(detail.getCapacity())
                .capacityUnit(detail.getCapacityUnit())
                .storageType(detail.getStorageType())
                .managementMethod(detail.getManagementMethod())
                .expirationPeriod(detail.getExpirationPeriod())
                .consumptionPeriod(detail.getConsumptionPeriod())
                .summerConsumptionPeriod(detail.getSummerConsumptionPeriod())
                .userName(detail.getUserName())
                // 입고 정보 (입고 건이 없으면 비워 둠)
                .manufactureAt(latest == null ? null : latest.getManufactureAt())
                .expirationDate(latest == null ? null : latest.getExpirationDate())
                .storeAt(latest == null ? null : latest.getStoreAt())
                .orderQuantity(latest == null ? 0 : latest.getOrderQuantity())
                // 사용 이력
                .usageList(usageList)
                .build();
    }

    // 직영점 재고 목록 (화면용)
    public PageInfo<StoreInventoryListResponseDTO> getStoreInventoryList(Long storeId, StoreInventorySearchRequestDTO request, int page) {
        PageHelper.startPage(page, PAGE_SIZE);
        List<InventoryListVO> list = getStoreInventoryList(storeId, request.getSubCategoryName(), request.getIngredientName());

        return new PageInfo<>(list).convert(vo -> StoreInventoryListResponseDTO.builder()
                .subCategoryName(vo.getSubCategoryName())
                .ingredientName(vo.getIngredientName())
                .storageType(vo.getStorageType())
                .currentQuantity(vo.getCurrentQuantity())
                .orderUnit(vo.getOrderUnit())
                .userName(vo.getUserName())
                .storeId(vo.getStoreId())
                .ingredientId(vo.getIngredientId())
                .build());
    }

    // 분류 드롭다운 목록
    public List<String> getSubCategoryList() {
        return inventoryRepository.getSubCategoryList();
    }

    // 직영점 재고 상세
    public StoreInventoryDetailResponseDTO getStoreInventoryDetail(Long storeId, Long ingredientId) {
        InventoryListVO detail = getInventoryDetail(storeId, ingredientId);
        if (detail == null) return null;

        List<StoreInventoryUsageResponseDTO> usageList =
                getInventoryUsageList(storeId, ingredientId).stream()
                        .map(u -> StoreInventoryUsageResponseDTO.builder()
                                .consumptionAt(u.getConsumptionAt())
                                .managementStartAt(u.getManagementStartAt())
                                .expirationAt(u.getExpirationAt())
                                .manufactureAt(u.getManufactureAt())
                                .storeAt(u.getStoreAt())
                                .orderQuantity(u.getOrderQuantity())
                                .usageQuantity(u.getUsageQuantity())
                                .orderUnit(u.getOrderUnit())
                                .build())
                        .toList();

        return StoreInventoryDetailResponseDTO.builder()
                .storeName(detail.getStoreName())
                .ingredientName(detail.getIngredientName())
                .currentQuantity(detail.getCurrentQuantity())
                .orderUnit(detail.getOrderUnit())
                .capacity(detail.getCapacity())
                .capacityUnit(detail.getCapacityUnit())
                .storageType(detail.getStorageType())
                .managementMethod(detail.getManagementMethod())
                .expirationPeriod(detail.getExpirationPeriod())
                .consumptionPeriod(detail.getConsumptionPeriod())
                .summerConsumptionPeriod(detail.getSummerConsumptionPeriod())
                .userName(detail.getUserName())
                .usageList(usageList)
                .build();
    }


    // 폐기유형 목록
    public List<String> getDisposalTypeList() {
        return disposalCategoryRepository.getDisposalTypes();
    }

    // 폐기유형별 사유 목록
    public List<String> getDisposalReasonList(String disposalType) {
        return disposalCategoryRepository.getDisposalReasonsByDisposalType(disposalType);
    }




    public void addStoreDisposal(UserDTO user, InventoryDisposalRequestDTO request) {
        if (!"STORE".equals(user.getRole()) || user.getStoreId() == null) {
            throw new IllegalArgumentException("직영점 직원만 폐기 요청할 수 있습니다.");
        }
        addDisposal(user.getStoreId(), user.getUserId(), request);
    }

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
        InventoryBatchVO batch = inventoryRepository.getInventoryBatchList(storeId, request.getIngredientId()).stream()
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

        disposalService.addDisposal(request.getOrderDetailId(), disposal);
    }

    public List<InventoryBatchResponseDTO> getInventoryBatchList(Long storeId, Long ingredientId) {
        return inventoryRepository.getInventoryBatchList(storeId, ingredientId).stream()
                .map(vo -> InventoryBatchResponseDTO.builder()
                        .orderDetailId(vo.getOrderDetailId())
                        .manufactureAt(vo.getManufactureAt())
                        .expirationDate(vo.getExpirationDate())
                        .storeAt(vo.getStoreAt())
                        .consumptionAt(vo.getConsumptionAt())
                        .orderQuantity(vo.getOrderQuantity())
                        .currentQuantity(vo.getCurrentQuantity())
                        .orderUnit(vo.getOrderUnit())
                        .build())
                .toList();
    }

}
