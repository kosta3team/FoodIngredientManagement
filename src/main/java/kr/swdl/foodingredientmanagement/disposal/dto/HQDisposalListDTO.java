package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class HQDisposalListDTO {
    private Long disposalId;
    private LocalDateTime disposalReqAt;
    private String storeName;
    private String ingredientName;
    private int disposalQuantity;
    private int disposalPrice;
    private String disposalType;
    private String processingMethod;
    private String disposalStatus;
    private LocalDateTime checkAt;
}
