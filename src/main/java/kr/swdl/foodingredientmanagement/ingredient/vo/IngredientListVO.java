package kr.swdl.foodingredientmanagement.ingredient.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientListVO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
public class IngredientListVO {
    private Long ingredientId;
    private String ingredientName;
    private String subCategoryName;
    private int capacity;
    private String capacityUnit;
    private String storageType;
    private int supplyPrice;
}
