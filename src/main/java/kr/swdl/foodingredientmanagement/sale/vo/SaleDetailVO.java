package kr.swdl.foodingredientmanagement.sale.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SaleDetailVO {
    private Long saleDetailId;
    private String menuName;      // 판매 메뉴
    private int saleQuantity;     // 수량
    private int salePrice;        // 단가
    private int amount;           // 금액 (수량 × 단가)
}
