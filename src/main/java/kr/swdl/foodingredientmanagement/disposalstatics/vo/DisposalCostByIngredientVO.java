package kr.swdl.foodingredientmanagement.disposalstatics.vo;

import lombok.Data;

@Data
public class DisposalCostByIngredientVO {
    private Long ingredientId;
    private String ingredientName;
    private int totalDisposalPrice;
    private int totalDisposalQuantity;
}
