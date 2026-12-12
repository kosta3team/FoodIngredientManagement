package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderListVO {

    private Long orderId;
    private LocalDateTime orderAt;
    private String ingredientName;
    private Integer ingredientCount;
    private Integer totalPrice;
    private String orderStatus;
    private LocalDateTime storeAt;
}
