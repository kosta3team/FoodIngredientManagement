package kr.swdl.foodingredientmanagement.disposalstatics.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IngredientDisposalQuantityRateDTO {
    private Long ingredientId;
    private String ingredientName;
    private String orderUnit;
    private Long totalOrderQuantity;
    private Long totalDisposalQuantity;
    private double disposalRatePct;
}
