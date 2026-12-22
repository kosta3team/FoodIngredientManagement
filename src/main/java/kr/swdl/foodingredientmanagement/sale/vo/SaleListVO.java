package kr.swdl.foodingredientmanagement.sale.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SaleListVO {
    private Long saleId;
    private LocalDateTime saleAt;     // 판매일시
    private String storeName;         // 직영점
    private String menuName;          // 대표 메뉴(첫 메뉴)
    private int menuCount;            // 메뉴 종류 수
    private int totalQuantity;        // 총 수량
    private int totalPrice;           // 총 판매금액
}
