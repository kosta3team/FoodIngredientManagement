package kr.swdl.foodingredientmanagement.controller.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderDetailDateUpdateDTO {
    private Long orderDetailId;
    private LocalDateTime manufactureAt;
    private LocalDateTime storeAt;
}