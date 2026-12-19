package kr.swdl.foodingredientmanagement.disposalstatics.vo;

import lombok.Data;

@Data
public class StoreIngredientDisposalQuantityRateVO {
    private Long storeId;
    private String storeName;
    private Long ingredientId;
    private String ingredientName;
    private String orderUnit;
    private Long totalOrderQuantity;
    private Long totalDisposalQuantity;
    private double disposalRatePct;
}
