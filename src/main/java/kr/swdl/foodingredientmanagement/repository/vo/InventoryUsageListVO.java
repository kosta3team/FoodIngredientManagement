package kr.swdl.foodingredientmanagement.repository.vo;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InventoryUsageListVO {

    private LocalDateTime consumptionAt;
    private LocalDateTime managementStartAt;
    private int usageQuantity;
    private String orderUnit;

    private LocalDateTime expirationAt;
    private LocalDateTime manufactureAt;
    private LocalDateTime storeAt;
    private int orderQuantity;




}
