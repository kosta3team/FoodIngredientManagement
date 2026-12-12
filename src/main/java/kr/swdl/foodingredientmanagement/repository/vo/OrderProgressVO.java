package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderProgressVO {
    private Long orderId;
    private LocalDateTime orderAt;
    private Integer totalPrice;
    private String orderStatus;
    private LocalDateTime appAt;
    private LocalDateTime storeAt;
}

