package kr.swdl.foodingredientmanagement.inventory.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class InventoryDTO {
    private Long orderDetailId;
    private int supplyPrice;
    private int currentQuantity;
}
