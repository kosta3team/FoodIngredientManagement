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
public class OrderRequestDTO {

    private Long orderId;
    private LocalDateTime orderAt;
    private LocalDateTime appAt;
    private Integer totalPrice;
    private Long userId;
    private Long storeId;

    private String storeName;
    private String firstIngredientName;
    private Long ingredientCount;
    private LocalDateTime storeAt;
    private String orderStatus;

    // 검색 조건
    private String startDate;
    private String endDate;
    private String dateType;
    
    private Integer size;
    private Integer page;
}
