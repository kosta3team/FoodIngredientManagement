package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HQDisposalSummaryDTO {
    private int pendingDisposalCount;
    private int todayDisposalCount;
    private int todayDisposalPrice;
}
