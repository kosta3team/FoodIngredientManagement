package kr.swdl.foodingredientmanagement.ingredient.controller;

import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientSearchRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.service.IngredientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientController
 * @since : 2026. 11. 29.
 */
@Controller
@RequiredArgsConstructor
public class IngredientController {
    private final IngredientService ingredientService;

    // 식재료 목록 화면
    @GetMapping("/hq/ingredients")
    public String ingredientList(Model model,
                                 @ModelAttribute("filter") IngredientSearchRequestDTO filter,
                                 @RequestParam(defaultValue = "1") int page) {
        model.addAttribute("list", ingredientService.getIngredientList(filter, page));
        model.addAttribute("subCategoryList", ingredientService.getSubCategoryList());
        model.addAttribute("storageTypeList", ingredientService.getStorageTypeList());
        return "ingredient/ingredientList";
    }
}
