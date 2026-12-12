package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InventoryListVO {
    private String storeName;

    private String ingredientName;
    private String storageType;
    private String orderUnit;

    private int currentQuantity;
    private LocalDateTime storeAt;

    private LocalDateTime managementStartAt;

    private String userName;
    private String subCategoryName;



    private String managementMethod;


    private int capacity;

    private String capacityUnit;
    private int expirationPeriod;
    private int consumptionPeriod;
    private int summerConsumptionPeriod;


    private Long orderDetailId;



    private LocalDateTime consumptionAt;

    private Long storeId;
    private Long ingredientId;



}
