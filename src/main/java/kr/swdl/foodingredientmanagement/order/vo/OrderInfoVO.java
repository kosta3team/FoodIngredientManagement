package kr.swdl.foodingredientmanagement.order.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderInfoVO {
    private Long orderId;
    private LocalDateTime orderAt;
    private String storeName;
    private String orderStatus;
    private LocalDateTime appAt;
    private LocalDateTime storeAt;
    private Integer totalPrice;
    private String userName;

}
