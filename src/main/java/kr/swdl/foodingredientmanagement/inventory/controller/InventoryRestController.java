package kr.swdl.foodingredientmanagement.inventory.controller;

import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryBatchResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryDisposalRequestDTO;
import kr.swdl.foodingredientmanagement.security.dto.UserDTO;
import kr.swdl.foodingredientmanagement.security.util.AuthUser;
import kr.swdl.foodingredientmanagement.disposal.service.DisposalService;
import kr.swdl.foodingredientmanagement.disposalcategory.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : StoreInventoryRestController
 * @since : 2026. 11. 26.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class InventoryRestController {
    private final InventoryService inventoryService;
    private final DisposalService disposalService;
    private final DisposalCategoryService disposalCategoryService;

    // 본사
    // 본사 재고 목록 (검색 + 페이징)
    @GetMapping("/inventory/list")
    public PageInfo<HQInventoryListResponseDTO> getHqInventoryList(@ModelAttribute HQInventorySearchRequestDTO request,
                                                                   @RequestParam(defaultValue = "1") int page) {
        return inventoryService.getHqInventoryList(request, page);
    }

    // 본사 재고 상세
    @GetMapping("/inventory/detail")
    public ResponseEntity<HQInventoryDetailResponseDTO> getHqInventoryDetail(@RequestParam Long storeId,
                                                                             @RequestParam Long ingredientId,
                                                                             @RequestParam Long orderDetailId) {
        HQInventoryDetailResponseDTO detail = inventoryService.getHqInventoryDetail(storeId, ingredientId, orderDetailId);
        return detail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(detail);
    }

    // 직영점
    // 직영점 재고 목록 (검색 + 페이징)
    @GetMapping("/store/inventory/list")
    public PageInfo<StoreInventoryListResponseDTO> getStoreInventoryList(@AuthUser UserDTO user,
                                                                         @ModelAttribute StoreInventorySearchRequestDTO request,
                                                                         @RequestParam(defaultValue = "1") int page) {
        return inventoryService.getStoreInventoryList(user.getStoreId(), request, page);
    }

    // 직영점 재고 상세
    @GetMapping("/store/inventory/detail")
    public ResponseEntity<StoreInventoryDetailResponseDTO> getStoreInventoryDetail(@AuthUser UserDTO user,
                                                                                   @RequestParam Long ingredientId) {
        StoreInventoryDetailResponseDTO detail = inventoryService.getStoreInventoryDetail(user.getStoreId(), ingredientId);
        return detail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(detail);
    }

    // 직영점 폐기 요청
    @PostMapping("/store/inventory/disposal")
    public ResponseEntity<Void> addStoreDisposal(@AuthUser UserDTO user,
                                                 @RequestBody InventoryDisposalRequestDTO request) {
        disposalService.addStoreDisposal(user, request);
        return ResponseEntity.ok().build();
    }

    // 폐기용 입고 건 목록
    @GetMapping("/inventory/batches")
    public List<InventoryBatchResponseDTO> getInventoryBatchList(@AuthUser UserDTO user,
                                                                 @RequestParam Long storeId,
                                                                 @RequestParam Long ingredientId) {
        Long target = "STORE".equals(user.getRole()) ? user.getStoreId() : storeId;
        return inventoryService.getInventoryBatchList(target, ingredientId);
    }

    // 폐기유형 목록
    @GetMapping("/inventory/disposal-types")
    public List<String> getDisposalTypeList() {
        return disposalCategoryService.getDisposalTypes();
    }

    // 폐기유형별 사유 목록
    @GetMapping("/inventory/disposal-reasons")
    public List<String> getDisposalReasonList(@RequestParam String disposalType) {
        return disposalCategoryService.getDisposalReasonsByDisposalType(disposalType);
    }

    // 본사 폐기 등록
    @PostMapping("/inventory/disposal")
    public ResponseEntity<Void> addHqDisposal(@AuthUser UserDTO user,
                                              @RequestBody InventoryDisposalRequestDTO request) {
        disposalService.addHqDisposal(user, request);
        return ResponseEntity.ok().build();
    }
}
