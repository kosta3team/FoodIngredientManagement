package kr.swdl.foodingredientmanagement.repository.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DailyDisposalTotalVO {
    private LocalDateTime disposalDate;
    private int disposalCount;
    private int totalDisposalQuantity;
    private int totalDisposalPrice;
}
