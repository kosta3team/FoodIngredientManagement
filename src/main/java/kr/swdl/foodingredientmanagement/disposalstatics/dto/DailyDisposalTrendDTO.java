package kr.swdl.foodingredientmanagement.disposalstatics.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class DailyDisposalTrendDTO {
    private LocalDate date;
    private long price;
    private long quantity;
}
