package kr.swdl.foodingredientmanagement.disposalstatics.dto;

import kr.swdl.foodingredientmanagement.disposalstatics.dto.DailyDisposalTotalDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DailyDisposalTrendDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostByIngredientDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostRankingStoreInfoDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.MainDashboardSummaryDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreOrderDisposalRateDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MainDashboardResponseDTO {

    // 상단 카드 및 통폐기율
    private MainDashboardSummaryDTO summary;

    // 매장 선택
    private Long selectedStoreId;
    private List<DisposalCostRankingStoreInfoDTO> storeList;

    // 최근 7일간 폐기 추이 그래프
    private List<DailyDisposalTrendDTO> dailyTrend;

    // 전체 직영점 통계
    private List<DisposalCostRankingStoreInfoDTO> storeDisposalCostRanking;
    private List<StoreOrderDisposalRateDTO> storeOrderDisposalRates;
    private List<DisposalCostByIngredientDTO> disposalCostsByIngredient;
    private List<DisposalTypeRateDTO> disposalTypeRates;
    private List<IngredientDisposalQuantityRateDTO> ingredientDisposalQuantityRates;
    private List<DailyDisposalTotalDTO> dailyDisposalTotals;
}
