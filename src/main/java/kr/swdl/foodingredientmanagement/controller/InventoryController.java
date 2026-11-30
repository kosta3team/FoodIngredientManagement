package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.controller.request.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.controller.request.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.dto.InventoryBatchResponseDTO;
import kr.swdl.foodingredientmanagement.dto.InventoryDisposalRequestDTO;
import kr.swdl.foodingredientmanagement.dto.UserDTO;
import kr.swdl.foodingredientmanagement.security.util.AuthUser;
import kr.swdl.foodingredientmanagement.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : HQInventoryController
 * @since : 2026. 11. 26.
 */
@Controller
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    // 본사 재고 목록 화면
    @GetMapping("/hq/inventory")
    public String hqInventoryList(Model model,
                                  @AuthUser UserDTO user,
                                  @ModelAttribute("filter") HQInventorySearchRequestDTO filter,
                                  @RequestParam(defaultValue = "1") int page) {
        model.addAttribute("list", inventoryService.getHqInventoryList(filter, page));
        model.addAttribute("loginUser", user);
        return "inventory/hqInventoryList";
    }

    // 직영점 재고 목록 화면
    @GetMapping("/store/inventory")
    public String storeInventoryList(Model model,
                                     @AuthUser UserDTO user,
                                     @ModelAttribute("filter") StoreInventorySearchRequestDTO filter,
                                     @RequestParam(defaultValue = "1") int page) {
        model.addAttribute("list", inventoryService.getStoreInventoryList(user.getStoreId(), filter, page));
        model.addAttribute("subCategoryList", inventoryService.getSubCategoryList());
        model.addAttribute("loginUser", user);
        return "inventory/storeInventoryList";
    }
}
