package kr.swdl.foodingredientmanagement.disposalstatics.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class DailyDisposalTotalDTO {
    private LocalDateTime disposalDate;
    private int disposalCount;
    private int totalDisposalQuantity;
    private int totalDisposalPrice;
}
