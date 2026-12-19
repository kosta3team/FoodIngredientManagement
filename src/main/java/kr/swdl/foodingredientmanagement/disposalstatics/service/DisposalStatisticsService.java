package kr.swdl.foodingredientmanagement.disposalstatics.service;

import kr.swdl.foodingredientmanagement.disposalstatics.dto.DailyDisposalTotalDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DailyDisposalTrendDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostByIngredientDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostRankingStoreInfoDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalRateToOrderByStoreDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.MainDashboardDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.MainDashboardSummaryDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreDisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreIngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreOrderDisposalRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.repository.DisposalStatisticsRepository;
import kr.swdl.foodingredientmanagement.disposalstatics.repository.StoreRepository;
import kr.swdl.foodingredientmanagement.disposalstatics.entity.Stores;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.DailyDisposalTotalVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.DisposalCostByIngredientVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.DisposalCostRankingStoreInfoVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.DisposalTypeRateVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.IngredientDisposalQuantityRateVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.IngredientDisposalRateToOrderByStoreVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.StoreDisposalTypeRateVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.StoreIngredientDisposalQuantityRateVO;
import kr.swdl.foodingredientmanagement.disposalstatics.vo.StoreOrderDisposalRateVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DisposalStatisticsService {

    private final DisposalStatisticsRepository disposalStatisticsRepository;
    private final StoreRepository storeRepository;

    // 전체 직영점의 전체 발주 대비 통폐기율
    public double getOrderDisposalRateUntilNow(
            LocalDate startDate, LocalDate endDate) {

        return disposalStatisticsRepository
                .getOrderDisposalRateUntilNow(startDate, endDate);
    }

    // 직영점별 발주 대비 통폐기율
    public List<StoreOrderDisposalRateDTO> getOrderDisposalRatesByStore(
            LocalDate startDate, LocalDate endDate) {

        return disposalStatisticsRepository
                .getOrderDisposalRatesByStore(startDate, endDate)
                .stream()
                .map(this::toStoreOrderDisposalRateDTO)
                .toList();
    }

    // 특정 직영점 식재료별 발주 대비 통폐기율
    public List<IngredientDisposalRateToOrderByStoreDTO> getStoreIngredientDisposalRates(
            Long storeId, LocalDate startDate, LocalDate endDate) {

        return disposalStatisticsRepository
                .getStoreIngredientDisposalRates(storeId, startDate, endDate)
                .stream()
                .map(this::toIngredientDisposalRateToOrderByStoreDTO)
                .toList();
    }

    // 전체 직영점 식재료별 폐기 비용
    public List<DisposalCostByIngredientDTO> getDisposalCostsByIngredient(
            LocalDate startDate, LocalDate endDate) {

        return disposalStatisticsRepository
                .getDisposalCostsByIngredient(startDate, endDate)
                .stream()
                .map(this::toDisposalCostByIngredientDTO)
                .toList();
    }

    // 특정 직영점 식재료별 폐기 비용
    public List<DisposalCostByIngredientDTO> getDisposalCostsByIngredientForStore(
            Long storeId, LocalDate startDate, LocalDate endDate) {

        return disposalStatisticsRepository
                .getDisposalCostsByIngredientForStore(storeId, startDate, endDate)
                .stream()
                .map(this::toDisposalCostByIngredientDTO)
                .toList();
    }

    // 직영점별 폐기 비용 순위
    public List<DisposalCostRankingStoreInfoDTO> getStoreDisposalCostRanking(
            LocalDate date) {

        return disposalStatisticsRepository
                .getStoreDisposalCostRanking(date)
                .stream()
                .map(this::toDisposalCostRankingStoreInfoDTO)
                .toList();
    }

    // 일자별 폐기 비용 및 수량
    public List<DailyDisposalTotalDTO> getDailyDisposalTotalsForPeriod(
            LocalDate today, int day) {

        return disposalStatisticsRepository
                .getDailyDisposalTotalsForPeriod(today, day)
                .stream()
                .map(this::toDailyDisposalTotalDTO)
                .toList();
    }

    // 특정 직영점 식재료별 발주 수량 대비 폐기 수량 비율
    public List<StoreIngredientDisposalQuantityRateDTO> getStoreIngredientDisposalQuantityRates(
            Long storeId) {

        return disposalStatisticsRepository
                .getStoreIngredientDisposalQuantityRates(storeId)
                .stream()
                .map(this::toStoreIngredientDisposalQuantityRateDTO)
                .toList();
    }

    // 전체 직영점 식재료별 발주 수량 대비 폐기 수량 비율
    public List<IngredientDisposalQuantityRateDTO> getIngredientDisposalQuantityRates() {

        return disposalStatisticsRepository
                .getIngredientDisposalQuantityRates()
                .stream()
                .map(this::toIngredientDisposalQuantityRateDTO)
                .toList();
    }

    // 특정 직영점 폐기 유형별 비율
    public List<StoreDisposalTypeRateDTO> getDisposalTypeRatesByStore(
            Long storeId) {

        return disposalStatisticsRepository
                .getDisposalTypeRatesByStore(storeId)
                .stream()
                .map(this::toStoreDisposalTypeRateDTO)
                .toList();
    }

    // 전체 직영점 폐기 유형별 비율
    public List<DisposalTypeRateDTO> getDisposalTypeRates() {

        return disposalStatisticsRepository
                .getDisposalTypeRates()
                .stream()
                .map(this::toDisposalTypeRateDTO)
                .toList();
    }

    public List<String> getStores() {
        return storeRepository.findAll().stream()
                .map(Stores::getStoreName)
                .toList();
    }

    // ==================== 메인 페이지 대시보드 ====================

    // 메인 페이지 상단 카드, 그래프, 전체 직영점 통계를 가공하여 반환
    public MainDashboardDTO getMainDashboard(LocalDate today) {

        // 전체 직영점의 전체 발주 대비 통폐기율
        double orderDisposalRate = getOrderDisposalRateUntilNow(null, null);

        // 직영점별 발주 대비 통폐기율
        List<StoreOrderDisposalRateDTO> storeOrderDisposalRates =
                getOrderDisposalRatesByStore(null, null);

        // 금일 직영점별 폐기 비용 순위
        List<DisposalCostRankingStoreInfoDTO> storeDisposalCostRanking =
                getStoreDisposalCostRanking(today);

        // 최근 7일간 일자별 폐기 비용 및 수량
        List<DailyDisposalTotalDTO> dailyDisposalTotals =
                getDailyDisposalTotalsForPeriod(today, 7);

        return MainDashboardDTO.builder()
                .summary(createMainDashboardSummary(
                        today, orderDisposalRate, storeOrderDisposalRates,
                        storeDisposalCostRanking, dailyDisposalTotals))
                .selectedStoreId(getDefaultStoreId(storeDisposalCostRanking))
                .storeList(storeDisposalCostRanking)
                .dailyTrend(createDailyDisposalTrend(today, dailyDisposalTotals))
                .storeDisposalCostRanking(storeDisposalCostRanking)
                .storeOrderDisposalRates(storeOrderDisposalRates)
                .disposalCostsByIngredient(getDisposalCostsByIngredient(null, null))
                .disposalTypeRates(getDisposalTypeRates())
                .ingredientDisposalQuantityRates(getIngredientDisposalQuantityRates())
                .dailyDisposalTotals(dailyDisposalTotals)
                .build();
    }

    // 상단 카드 데이터
    private MainDashboardSummaryDTO createMainDashboardSummary(
            LocalDate today,
            double orderDisposalRate,
            List<StoreOrderDisposalRateDTO> storeOrderDisposalRates,
            List<DisposalCostRankingStoreInfoDTO> storeDisposalCostRanking,
            List<DailyDisposalTotalDTO> dailyDisposalTotals) {

        return MainDashboardSummaryDTO.builder()
                .today(today)
                .totalDisposalPriceForWeek(dailyDisposalTotals.stream()
                        .mapToLong(DailyDisposalTotalDTO::getTotalDisposalPrice)
                        .sum())
                .totalDisposalCountForWeek(dailyDisposalTotals.stream()
                        .mapToLong(DailyDisposalTotalDTO::getDisposalCount)
                        .sum())
                .totalDisposalPriceForToday(storeDisposalCostRanking.stream()
                        .mapToLong(DisposalCostRankingStoreInfoDTO::getTotalDisposalPrice)
                        .sum())
                .orderDisposalRate(orderDisposalRate)
                .totalOrderCount(storeOrderDisposalRates.stream()
                        .mapToLong(StoreOrderDisposalRateDTO::getTotalOrderCount)
                        .sum())
                .totalDisposalCount(storeOrderDisposalRates.stream()
                        .mapToLong(StoreOrderDisposalRateDTO::getTotalDisposalCount)
                        .sum())
                .build();
    }

    // 기본 직영점 지정 (storeId 가 가장 작은 직영점)
    private Long getDefaultStoreId(
            List<DisposalCostRankingStoreInfoDTO> storeDisposalCostRanking) {

        return storeDisposalCostRanking.stream()
                .map(DisposalCostRankingStoreInfoDTO::getStoreId)
                .min(Long::compareTo)
                .orElse(null);
    }

    // 최근 7일 그래프 데이터 (데이터가 없는 날은 0)
    private List<DailyDisposalTrendDTO> createDailyDisposalTrend(
            LocalDate today,
            List<DailyDisposalTotalDTO> dailyDisposalTotals) {

        List<DailyDisposalTrendDTO> dailyTrend = new ArrayList<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);

            DailyDisposalTotalDTO daily = dailyDisposalTotals.stream()
                    .filter(dto -> date.equals(dto.getDisposalDate().toLocalDate()))
                    .findFirst()
                    .orElse(null);

            dailyTrend.add(DailyDisposalTrendDTO.builder()
                    .date(date)
                    .price(daily == null ? 0L : daily.getTotalDisposalPrice())
                    .quantity(daily == null ? 0L : daily.getTotalDisposalQuantity())
                    .build());
        }

        return dailyTrend;
    }

    // ==================== VO -> DTO 변환 ====================
    private StoreOrderDisposalRateDTO toStoreOrderDisposalRateDTO(StoreOrderDisposalRateVO vo) {

        return StoreOrderDisposalRateDTO.builder()
                .storeId(vo.getStoreId())
                .storeName(vo.getStoreName())
                .totalOrderCount(vo.getTotalOrderCount())
                .totalDisposalCount(vo.getTotalDisposalCount())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }

    private IngredientDisposalRateToOrderByStoreDTO toIngredientDisposalRateToOrderByStoreDTO(
            IngredientDisposalRateToOrderByStoreVO vo) {

        return IngredientDisposalRateToOrderByStoreDTO.builder()
                .storeId(vo.getStoreId())
                .storeName(vo.getStoreName())
                .ingredientId(vo.getIngredientId())
                .ingredientName(vo.getIngredientName())
                .totalOrderCount(vo.getTotalOrderCount())
                .totalDisposalCount(vo.getTotalDisposalCount())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }

    private DisposalCostByIngredientDTO toDisposalCostByIngredientDTO(
            DisposalCostByIngredientVO vo) {

        return DisposalCostByIngredientDTO.builder()
                .ingredientId(vo.getIngredientId())
                .ingredientName(vo.getIngredientName())
                .totalDisposalPrice(vo.getTotalDisposalPrice())
                .totalDisposalQuantity(vo.getTotalDisposalQuantity())
                .build();
    }

    private DisposalCostRankingStoreInfoDTO toDisposalCostRankingStoreInfoDTO(
            DisposalCostRankingStoreInfoVO vo) {

        return DisposalCostRankingStoreInfoDTO.builder()
                .storeId(vo.getStoreId())
                .storeName(vo.getStoreName())
                .totalDisposalPrice(vo.getTotalDisposalPrice())
                .totalDisposalQuantity(vo.getTotalDisposalQuantity())
                .build();
    }

    private DailyDisposalTotalDTO toDailyDisposalTotalDTO(
            DailyDisposalTotalVO vo) {

        return DailyDisposalTotalDTO.builder()
                .disposalDate(vo.getDisposalDate())
                .disposalCount(vo.getDisposalCount())
                .totalDisposalQuantity(vo.getTotalDisposalQuantity())
                .totalDisposalPrice(vo.getTotalDisposalPrice())
                .build();
    }

    private StoreIngredientDisposalQuantityRateDTO toStoreIngredientDisposalQuantityRateDTO(
            StoreIngredientDisposalQuantityRateVO vo) {

        return StoreIngredientDisposalQuantityRateDTO.builder()
                .storeId(vo.getStoreId())
                .storeName(vo.getStoreName())
                .ingredientId(vo.getIngredientId())
                .ingredientName(vo.getIngredientName())
                .orderUnit(vo.getOrderUnit())
                .totalOrderQuantity(vo.getTotalOrderQuantity())
                .totalDisposalQuantity(vo.getTotalDisposalQuantity())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }

    private IngredientDisposalQuantityRateDTO toIngredientDisposalQuantityRateDTO(
            IngredientDisposalQuantityRateVO vo) {

        return IngredientDisposalQuantityRateDTO.builder()
                .ingredientId(vo.getIngredientId())
                .ingredientName(vo.getIngredientName())
                .orderUnit(vo.getOrderUnit())
                .totalOrderQuantity(vo.getTotalOrderQuantity())
                .totalDisposalQuantity(vo.getTotalDisposalQuantity())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }

    private StoreDisposalTypeRateDTO toStoreDisposalTypeRateDTO(
            StoreDisposalTypeRateVO vo) {

        return StoreDisposalTypeRateDTO.builder()
                .storeId(vo.getStoreId())
                .storeName(vo.getStoreName())
                .disposalType(vo.getDisposalType())
                .disposalCount(vo.getDisposalCount())
                .totalDisposalCount(vo.getTotalDisposalCount())
                .disposalRate(vo.getDisposalRate())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }

    private DisposalTypeRateDTO toDisposalTypeRateDTO(
            DisposalTypeRateVO vo) {

        return DisposalTypeRateDTO.builder()
                .disposalType(vo.getDisposalType())
                .disposalCount(vo.getDisposalCount())
                .totalDisposalCount(vo.getTotalDisposalCount())
                .disposalRate(vo.getDisposalRate())
                .disposalRatePct(vo.getDisposalRatePct())
                .build();
    }
}
