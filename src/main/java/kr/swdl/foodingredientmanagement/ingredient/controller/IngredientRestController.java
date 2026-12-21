package kr.swdl.foodingredientmanagement.ingredient.controller;

import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientAddRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDeleteRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDetailResponseDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientListResponseDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientSearchRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.service.IngredientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientRestController
 * @since : 2026. 11. 29.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class IngredientRestController {
    private final IngredientService ingredientService;

    // 식재료 목록 검색
    @GetMapping("/ingredient/list")
    public PageInfo<IngredientListResponseDTO> getIngredientList(@ModelAttribute IngredientSearchRequestDTO request,
                                                                 @RequestParam(defaultValue = "1") int page) {
        return ingredientService.getIngredientList(request, page);
    }

    // 식재료 상세
    @GetMapping("/ingredient/detail")
    public ResponseEntity<IngredientDetailResponseDTO> getIngredientDetail(@RequestParam Long ingredientId) {
        IngredientDetailResponseDTO detail = ingredientService.getIngredientDetail(ingredientId);
        return detail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(detail);
    }

    // 대분류별 소분류 목록 (등록 모달)
    @GetMapping("/ingredient/sub-categories")
    public List<String> getSubCategoryList(@RequestParam String majorCategoryName) {
        return ingredientService.getSubCategoryListByMajor(majorCategoryName);
    }

    // 식재료 등록
    @PostMapping("/ingredient")
    public ResponseEntity<Long> addIngredient(@RequestBody IngredientAddRequestDTO request) {
        Long ingredientId = ingredientService.addIngredient(request);
        return ResponseEntity.ok(ingredientId);
    }

    // 식재료 수정
    @PutMapping("/ingredient/{ingredientId}")
    public ResponseEntity<Void> updateIngredient(@PathVariable Long ingredientId,
                                                 @RequestBody IngredientAddRequestDTO request) {
        ingredientService.updateIngredient(ingredientId, request);
        return ResponseEntity.ok().build();
    }

    // 선택 식재료 삭제
    @DeleteMapping("/ingredient")
    public ResponseEntity<Integer> deleteIngredients(@RequestBody IngredientDeleteRequestDTO request) {
        return ResponseEntity.ok(ingredientService.deleteIngredients(request));
    }
}
