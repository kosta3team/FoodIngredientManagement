package kr.swdl.foodingredientmanagement.disposalstatics.controller;

import kr.swdl.foodingredientmanagement.controller.response.MainDashboardResponseDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostByIngredientDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalRateToOrderByStoreDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.MainDashboardDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreDisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreIngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.service.DisposalStatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class DisposalStatisticsController {

    private final DisposalStatisticsService disposalStatisticsService;


    // 메인 페이지 대시보드 (상단 카드, 그래프, 전체 직영점 통계)
    @GetMapping("/main/dashboard")
    public ResponseEntity<?> getMainDashboard() {
        MainDashboardDTO dto = disposalStatisticsService.getMainDashboard(LocalDate.now());
        return ResponseEntity.ok(MainDashboardResponseDTO.builder()
                .summary(dto.getSummary())
                .selectedStoreId(dto.getSelectedStoreId())
                .storeList(dto.getStoreList())
                .dailyTrend(dto.getDailyTrend())
                .storeDisposalCostRanking(dto.getStoreDisposalCostRanking())
                .storeOrderDisposalRates(dto.getStoreOrderDisposalRates())
                .disposalCostsByIngredient(dto.getDisposalCostsByIngredient())
                .disposalTypeRates(dto.getDisposalTypeRates())
                .ingredientDisposalQuantityRates(dto.getIngredientDisposalQuantityRates())
                .dailyDisposalTotals(dto.getDailyDisposalTotals())
                .build());
    }


    // 특정 직영점 식재료별 폐기 비용
    @GetMapping("/ingredientDisposalCosts/{storeId}")
    public List<DisposalCostByIngredientDTO>
    getDisposalCostsByIngredientForStore(
            @PathVariable("storeId") Long storeId
    ) {

        return disposalStatisticsService
                .getDisposalCostsByIngredientForStore(
                        storeId,
                        null,
                        null
                );
    }


    // 특정 직영점 폐기 유형별 비율
    @GetMapping("/disposalTypeRates/{storeId}")
    public List<StoreDisposalTypeRateDTO>
    getDisposalTypeRatesByStore(
            @PathVariable("storeId") Long storeId
    ) {

        return disposalStatisticsService
                .getDisposalTypeRatesByStore(storeId);
    }


    // 특정 직영점 식재료별 수량 폐기율
    @GetMapping("/ingredientDisposalQuantityRates/{storeId}")
    public List<StoreIngredientDisposalQuantityRateDTO>
    getStoreIngredientDisposalQuantityRates(
            @PathVariable("storeId") Long storeId
    ) {

        return disposalStatisticsService
                .getStoreIngredientDisposalQuantityRates(storeId);
    }


    // 특정 직영점 식재료별 건수 폐기율
    @GetMapping("/ingredientDisposalCountRates/{storeId}")
    public List<IngredientDisposalRateToOrderByStoreDTO>
    getStoreIngredientDisposalRates(
            @PathVariable("storeId") Long storeId
    ) {

        return disposalStatisticsService
                .getStoreIngredientDisposalRates(
                        storeId,
                        null,
                        null
                );
    }
}
