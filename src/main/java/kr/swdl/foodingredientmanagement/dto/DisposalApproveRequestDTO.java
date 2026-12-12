package kr.swdl.foodingredientmanagement.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DisposalApproveRequestDTO {
    private String disposalStatus;
    private String rejectReason;
}
