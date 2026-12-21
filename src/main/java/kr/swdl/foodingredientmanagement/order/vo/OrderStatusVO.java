package kr.swdl.foodingredientmanagement.order.vo;

import lombok.Data;

@Data
public class OrderStatusVO {
    private Long orderId;
    private Long orderDetailId;
    private String orderStatus;
    private String rejectReason;
}
