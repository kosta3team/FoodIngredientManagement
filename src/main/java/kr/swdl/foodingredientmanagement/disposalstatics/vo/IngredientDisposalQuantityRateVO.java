package kr.swdl.foodingredientmanagement.disposalstatics.vo;

import lombok.Data;

@Data
public class IngredientDisposalQuantityRateVO {
    private Long ingredientId;
    private String ingredientName;
    private String orderUnit;
    private Long totalOrderQuantity;
    private Long totalDisposalQuantity;
    private double disposalRatePct;
}
