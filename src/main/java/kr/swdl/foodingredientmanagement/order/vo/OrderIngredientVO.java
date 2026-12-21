package kr.swdl.foodingredientmanagement.order.vo;

import lombok.Data;

@Data   
public class OrderIngredientVO {
    private Long ingredientId;
    private String ingredientName;
    private int supplyPrice;
    private int supplyQuantity;
}
