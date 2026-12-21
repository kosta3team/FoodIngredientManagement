package kr.swdl.foodingredientmanagement.ingredient.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientSearchRequestDTO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
public class IngredientSearchRequestDTO {
    private String subCategoryName;   // 분류
    private String storageType;       // 보관유형
    private String ingredientName;    // 식재료명
}
