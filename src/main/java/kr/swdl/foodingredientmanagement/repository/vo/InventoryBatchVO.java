package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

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
    private LocalDateTime manufactureAt;     // 제조일자
    private LocalDateTime expirationDate;    // 유통기한
    private LocalDateTime storeAt;           // 입고일시
    private LocalDateTime consumptionAt;     // 소비기한
    private int orderQuantity;           // 입고수량
    private int currentQuantity;         // 남은 수량
    private String orderUnit;            // 단위
}
