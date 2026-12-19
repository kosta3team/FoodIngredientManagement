package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Data;


@Data
public class DisposalApproveRequestDTO {
    private String disposalStatus;
    private String rejectReason;
}
