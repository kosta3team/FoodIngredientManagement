package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class StoreDisposalListVO {
    private Long disposalId;
    private LocalDateTime disposalReqAt;
    private String ingredientName;
    private int disposalQuantity;
    private int disposalPrice;
    private String disposalType;
    private String processingMethod;
    private String disposalStatus;
    private LocalDateTime checkAt;
}
