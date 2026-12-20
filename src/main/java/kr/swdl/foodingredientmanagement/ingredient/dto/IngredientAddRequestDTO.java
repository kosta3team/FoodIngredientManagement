package kr.swdl.foodingredientmanagement.ingredient.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientAddRequestDTO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
public class IngredientAddRequestDTO {
    // 기본 식재료 정보
    private String ingredientName;
    private String majorCategoryName;
    private String subCategoryName;
    private String orderUnit;
    private Integer capacity;
    private String capacityUnit;

    // 보관 및 소비기한 정보
    private String storageType;
    private Integer expirationPeriod;
    private String managementMethod;
    private Integer consumptionPeriod;
    private Integer summerConsumptionPeriod;

    // 공급 정보
    private Integer supplyPrice;
    private Integer supplyQuantity;
}
