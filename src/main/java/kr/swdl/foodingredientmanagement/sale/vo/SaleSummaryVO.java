package kr.swdl.foodingredientmanagement.sale.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SaleSummaryVO {
    private long todayPrice;   // 오늘 판매 금액
    private long monthPrice;   // 이번달 판매 금액
    private int todayCount;    // 오늘 판매 건수
    private int monthCount;    // 이번달 판매 건수
}
