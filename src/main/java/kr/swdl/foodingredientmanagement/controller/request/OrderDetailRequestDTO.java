package kr.swdl.foodingredientmanagement.controller.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailRequestDTO {
    private Long orderDetailId;

    private Long ingredientId;

    private Integer orderQuantity;

    private Integer supplyPrice;

    private Integer orderPrice;

    private LocalDateTime manufactureAt;

    private LocalDateTime storeAt;

    private LocalDateTime appAt;

    private String orderStatus;

    private String rejectReason;

    private Integer supplyQuantity;

    private Integer currentQuantity;

    private Long orderId;
}
