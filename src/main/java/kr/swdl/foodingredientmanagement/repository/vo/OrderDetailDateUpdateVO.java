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
public class OrderDetailDateUpdateVO {

    private Long orderDetailId;

    private LocalDateTime manufactureAt;

    private LocalDateTime storeAt;

    private Long storeId;
}