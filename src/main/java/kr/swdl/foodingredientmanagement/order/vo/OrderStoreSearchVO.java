package kr.swdl.foodingredientmanagement.order.vo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderStoreSearchVO {
    private Long storeId;
    private Long orderId;

    private String startDate;
    private String endDate;
    private String dateType;
    private String orderStatus;

    private Integer page;
    private Integer size;

}
