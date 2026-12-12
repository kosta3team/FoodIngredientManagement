package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InventoryOrderVO {

    // 입고 정보
    private LocalDateTime manufactureAt;
    private LocalDateTime expirationDate;
    private LocalDateTime storeAt;
    private int orderQuantity;
    private String orderUnit;

    private Long orderDetailId;

}
