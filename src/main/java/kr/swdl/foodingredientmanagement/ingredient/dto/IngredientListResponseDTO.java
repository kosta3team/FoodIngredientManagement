package kr.swdl.foodingredientmanagement.ingredient.dto;

import lombok.Builder;
import lombok.Data;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientListResponseDTO
 * @since : 2026. 11. 29.
 */
@Data
@Builder
public class IngredientListResponseDTO {
    private Long ingredientId;
    private String ingredientName;
    private String subCategoryName;
    private int capacity;
    private String capacityUnit;
    private String storageType;
    private int supplyPrice;
}
