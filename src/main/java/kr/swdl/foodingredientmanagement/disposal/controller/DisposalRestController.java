package kr.swdl.foodingredientmanagement.disposal.controller;

import kr.swdl.foodingredientmanagement.disposal.dto.DisposalAppInfoRequestDTO;
import kr.swdl.foodingredientmanagement.controller.response.DisposalDetailResponseDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalAppInfoDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalApproveRequestDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.DisposalDetailDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.security.dto.UserDTO;
import kr.swdl.foodingredientmanagement.security.util.AuthUser;
import kr.swdl.foodingredientmanagement.disposalcategory.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.disposal.service.DisposalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class DisposalRestController {

    private final DisposalService disposalService;
    private final DisposalCategoryService disposalCategoryService;

    @GetMapping("/hq/disposalList")
    public ResponseEntity<?> getHqDisposalList(
            @AuthUser UserDTO userDTO,
            @ModelAttribute HqDisposalSerachFilterDTO filter,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok().body(disposalService.getHqDisposals(filter, userDTO.getUserId(), page, size));
    }

    @GetMapping("/disposalTypeList")
    public ResponseEntity<?> getDisposalTypeList() {
        return ResponseEntity.ok().body(disposalCategoryService.getDisposalTypes());
    }

    @PatchMapping("/hq/approve/{disposalId}")
    public void approveDisposal(
            @AuthUser UserDTO userDTO,
            @PathVariable("disposalId") Long disposalId,
            @RequestBody DisposalApproveRequestDTO disposalApproveRequestDTO) {
        disposalService.approveDisposal(userDTO.getUserId(), disposalId
                , DisposalDTO.builder()
                        .disposalId(disposalId)
                        .disposalStatus(disposalApproveRequestDTO.getDisposalStatus())
                        .rejectReason(disposalApproveRequestDTO.getRejectReason()).build());
    }

    @GetMapping("/hq/disposalSummary")
    public ResponseEntity<?> getHqDisposalSummary(@AuthUser UserDTO userDTO) {
        return ResponseEntity.ok(disposalService.getHqDisposalSummary(userDTO.getUserId()));
    }

    @PatchMapping("/store/disposalApproveInfo/{disposalId}")
    public void updateDisposalAppInfo(
            @AuthUser UserDTO userDTO,
            @PathVariable("disposalId") Long disposalId,
            @ModelAttribute DisposalAppInfoRequestDTO disposalAppInfoRequestDTO) {
        disposalService.updateDisposalAppInfo(userDTO.getUserId(), disposalId, DisposalAppInfoDTO.builder()
                .disposalImg(disposalAppInfoRequestDTO.getDisposalImg()).build());
    }

    @GetMapping("/store/disposalList")
    public ResponseEntity<?> getStoreDisposalList(
            @AuthUser UserDTO userDTO,
            @ModelAttribute StoreDisposalSerachFilterDTO filter,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok().body(disposalService.getStoreDisposals(filter, userDTO.getStoreId(), page, size));
    }

    @DeleteMapping("/store/disposal/{disposalId}")
    public void deleteDisposal(@PathVariable("disposalId") Long disposalId) {
        disposalService.deleteDisposal(disposalId);
    }

    @GetMapping("/store/needToUpdateAppInfoCount")
    public ResponseEntity<?> getCountNeedToUpdateAppInfoByStoreId(
            @AuthUser UserDTO userDTO) {
        return ResponseEntity.ok(disposalService.getCountNeedToUpdateAppInfoByStoreId(userDTO.getStoreId()));
    }

    @GetMapping("/disposal/{disposalId}")
    public ResponseEntity<?> getDisposalDetailByDisposalId(
            @AuthUser UserDTO userDTO,
            @PathVariable("disposalId") Long disposalId) {
        DisposalDetailDTO dto = disposalService.getDisposalDetailByDisposalId(disposalId);
        return ResponseEntity.ok(DisposalDetailResponseDTO.builder()
                .disposalId(dto.getDisposalId())
                .orderDetailId(dto.getOrderDetailId())
                .disposalUnit(dto.getDisposalUnit())
                .disposalStatus(dto.getDisposalStatus())
                .storeName(dto.getStoreName())
                .ingredientName(dto.getIngredientName())
                .processingMethod(dto.getProcessingMethod())
                .disposalQuantity(dto.getDisposalQuantity())
                .orderUnit(dto.getOrderUnit())
                .disposalReqAt(dto.getDisposalReqAt())
                .reqUserId(dto.getReqUserId())
                .reqUserName(dto.getReqUserName())
                .reqUserRole(dto.getReqUserRole())
                .disposalAppAt(dto.getDisposalAppAt())
                .appUserId(dto.getAppUserId())
                .appUserName(dto.getAppUserName())
                .appUserRole(dto.getAppUserRole())
                .disposalType(dto.getDisposalType())
                .disposalReason(dto.getDisposalReason())
                .disposalDetailReason(dto.getDisposalDetailReason())
                .rejectReason(dto.getRejectReason())
                .supplyPrice(dto.getSupplyPrice())
                .disposalPrice(dto.getDisposalPrice())
                .disposalAppInfoId(dto.getDisposalAppInfoId())
                .checkAt(dto.getCheckAt())
                .checkUserId(dto.getCheckUserId())
                .checkUserName(dto.getCheckUserName())
                .checkUserRole(dto.getCheckUserRole())
                .disposalImg(dto.getDisposalImg())
                .role(userDTO.getRole())
                .build());
    }
}
