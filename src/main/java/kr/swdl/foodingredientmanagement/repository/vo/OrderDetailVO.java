package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailVO {

    private Long orderDetailId;

    private int orderQuantity;

    private int supplyPrice;

    private LocalDateTime manufactureAt;

    private LocalDateTime storeAt;

    private LocalDateTime appAt;

    private String orderStatus;

    private int orderPrice;

    private String rejectReason;

    private int currentQuantity;

    private Long orderId;

    private Long ingredientId;
}