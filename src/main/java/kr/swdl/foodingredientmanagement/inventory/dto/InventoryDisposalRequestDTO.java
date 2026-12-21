package kr.swdl.foodingredientmanagement.inventory.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : InventoryDisposalRequestDTO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
public class InventoryDisposalRequestDTO {
    private Long ingredientId;
    private Long orderDetailId;
    private String processingMethod;      // 정기폐기 / 수시폐기
    private String disposalType;          // 폐기유형
    private String disposalReason;        // 폐기사유
    private String disposalDetailReason;  // 상세 사유

    private Long storeId;
}
