package kr.swdl.foodingredientmanagement.inventory.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : InventoryBatchResponseDTO
 * @since : 2026. 11. 29.
 */
@Data
@Builder
public class InventoryBatchResponseDTO {
    private Long orderDetailId;
    private LocalDateTime manufactureAt;
    private LocalDateTime expirationDate;
    private LocalDateTime storeAt;
    private LocalDateTime consumptionAt;
    private int orderQuantity;
    private int currentQuantity;
    private String orderUnit;
}
