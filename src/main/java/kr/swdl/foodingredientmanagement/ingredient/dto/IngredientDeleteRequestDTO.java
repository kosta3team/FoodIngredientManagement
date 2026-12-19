package kr.swdl.foodingredientmanagement.ingredient.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientDeleteRequestDTO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
public class IngredientDeleteRequestDTO {
    private List<Long> ingredientIds;   // 선택한 식재료 ID 목록
}
