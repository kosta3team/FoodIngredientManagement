package kr.swdl.foodingredientmanagement.disposalstatics.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class MainDashboardSummaryDTO {
    private LocalDate today;
    private long totalDisposalPriceForWeek;
    private long totalDisposalCountForWeek;
    private long totalDisposalPriceForToday;
    private double orderDisposalRate;
    private long totalOrderCount;
    private long totalDisposalCount;
}
