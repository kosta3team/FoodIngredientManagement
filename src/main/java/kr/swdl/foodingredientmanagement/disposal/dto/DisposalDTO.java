package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class DisposalDTO {
    private Long disposalId;
    private String disposalUnit;
    private LocalDateTime disposalReqAt;
    private LocalDateTime disposalAppAt;
    private Long reqUserId;
    private String disposalStatus;
    private String processingMethod;
    private String disposalType;
    private String disposalReason;
    private String disposalDetailReason;
    private String rejectReason;
    private int disposalQuantity;
    private int disposalPrice;
    private Long orderDetailId;
}
