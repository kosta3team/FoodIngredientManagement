package kr.swdl.foodingredientmanagement.inventory.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.sql.Timestamp;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : InventoryBatchVO
 * @since : 2026. 11. 29.
 */
@Data
@NoArgsConstructor
@ToString
public class InventoryBatchVO {
    private Long orderDetailId;          // 입고 건 번호
    private Timestamp manufactureAt;     // 제조일자
    private Timestamp expirationDate;    // 유통기한
    private Timestamp storeAt;           // 입고일시
    private Timestamp consumptionAt;     // 소비기한
    private int orderQuantity;           // 입고수량
    private int currentQuantity;         // 남은 수량
    private String orderUnit;            // 단위
}
