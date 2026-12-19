package kr.swdl.foodingredientmanagement.repository;

import kr.swdl.foodingredientmanagement.disposalstatics.dto.DailyDisposalTotalDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostByIngredientDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalCostRankingStoreInfoDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.DisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.IngredientDisposalRateToOrderByStoreDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreDisposalTypeRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreIngredientDisposalQuantityRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.dto.StoreOrderDisposalRateDTO;
import kr.swdl.foodingredientmanagement.disposalstatics.service.DisposalStatisticsService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@Slf4j
public class DisposalStatisticsRepositoryTest {

    @Autowired
    private DisposalStatisticsService disposalStatisticsService;

    @Test
    public void 발주대비_폐기율_현재일시_누적() {
        double rate = disposalStatisticsService
                .getOrderDisposalRateUntilNow(null, null);

        log.info("{}", rate);
    }

    @Test
    public void 직영점별_발주_대비_폐기율() {
        List<StoreOrderDisposalRateDTO> orderDisposalRatesByStore =
                disposalStatisticsService
                        .getOrderDisposalRatesByStore(null, null);

        for (StoreOrderDisposalRateDTO info : orderDisposalRatesByStore) {
            log.info("{}", info);
        }
    }

    @Test
    public void 특정직영점_식재료별_발주_대비_폐기율() {
        List<IngredientDisposalRateToOrderByStoreDTO> list =
                disposalStatisticsService
                        .getStoreIngredientDisposalRates(1L, null, null);

        for (IngredientDisposalRateToOrderByStoreDTO info : list) {
            log.info("{}", info);
        }
    }

    @Test
    public void 전체직영점_식재료별_폐기_비용() {
        List<DisposalCostByIngredientDTO> disposalCostsByIngredient =
                disposalStatisticsService
                        .getDisposalCostsByIngredient(null, null);

        for (DisposalCostByIngredientDTO info : disposalCostsByIngredient) {
            log.info("{}", info);
        }
    }

    @Test
    public void 특정직영점_식재료별_폐기_비용() {
        List<DisposalCostByIngredientDTO> disposalCostsByIngredientForStore =
                disposalStatisticsService
                        .getDisposalCostsByIngredientForStore(1L, null, null);

        for (DisposalCostByIngredientDTO info : disposalCostsByIngredientForStore) {
            log.info("{}", info);
        }
    }

    @Test
    public void 직영점별_폐기_비용_순위() {
        List<DisposalCostRankingStoreInfoDTO> storeDisposalCostRanking =
                disposalStatisticsService
                        .getStoreDisposalCostRanking(LocalDate.now().minusDays(4));

        log.info("{}", LocalDate.now().minusDays(4));

        for (DisposalCostRankingStoreInfoDTO info : storeDisposalCostRanking) {
            log.info("{}", info);
        }
    }

    @Test
    public void 일자별_폐기_비용_및_수량() {
        List<DailyDisposalTotalDTO> dailyDisposalTotalsForPeriod =
                disposalStatisticsService
                        .getDailyDisposalTotalsForPeriod(LocalDate.now(), 7);

        for (DailyDisposalTotalDTO info : dailyDisposalTotalsForPeriod) {
            log.info("{}", info);
        }
    }

    @Test
    void 특정_직영점_식재료별_발주_수량_대비_폐기_수량_비율_조회() {

        Long storeId = 1L;

        List<StoreIngredientDisposalQuantityRateDTO> result =
                disposalStatisticsService
                        .getStoreIngredientDisposalQuantityRates(storeId);

        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());

        result.forEach(dto -> {

            Assertions.assertEquals(storeId, dto.getStoreId());
            Assertions.assertNotNull(dto.getIngredientId());
            Assertions.assertNotNull(dto.getIngredientName());
            Assertions.assertNotNull(dto.getOrderUnit());
            Assertions.assertNotNull(dto.getTotalOrderQuantity());
            Assertions.assertNotNull(dto.getTotalDisposalQuantity());
            Assertions.assertNotNull(dto.getDisposalRatePct());

            log.info(
                    "직영점: {} | 식재료: {} | 발주 수량: {}{} | 폐기 수량: {}{} | 폐기율: {}%",
                    dto.getStoreName(),
                    dto.getIngredientName(),
                    dto.getTotalOrderQuantity(),
                    dto.getOrderUnit(),
                    dto.getTotalDisposalQuantity(),
                    dto.getOrderUnit(),
                    dto.getDisposalRatePct()
            );
        });
    }

    @Test
    void 전체_식재료별_발주_수량_대비_폐기_수량_비율_조회() {

        List<IngredientDisposalQuantityRateDTO> result =
                disposalStatisticsService
                        .getIngredientDisposalQuantityRates();

        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());

        result.forEach(dto -> {

            Assertions.assertNotNull(dto.getIngredientId());
            Assertions.assertNotNull(dto.getIngredientName());
            Assertions.assertNotNull(dto.getOrderUnit());
            Assertions.assertNotNull(dto.getTotalOrderQuantity());
            Assertions.assertNotNull(dto.getTotalDisposalQuantity());
            Assertions.assertNotNull(dto.getDisposalRatePct());

            log.info(
                    "식재료: {} | 발주 수량: {}{} | 폐기 수량: {}{} | 폐기율: {}%",
                    dto.getIngredientName(),
                    dto.getTotalOrderQuantity(),
                    dto.getOrderUnit(),
                    dto.getTotalDisposalQuantity(),
                    dto.getOrderUnit(),
                    dto.getDisposalRatePct()
            );
        });
    }

    @Test
    void 특정_직영점_폐기_유형별_비율_조회() {

        Long storeId = 1L;

        List<StoreDisposalTypeRateDTO> result =
                disposalStatisticsService
                        .getDisposalTypeRatesByStore(storeId);

        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());

        result.forEach(dto -> {

            Assertions.assertEquals(storeId, dto.getStoreId());
            Assertions.assertNotNull(dto.getStoreName());
            Assertions.assertNotNull(dto.getDisposalType());
            Assertions.assertNotNull(dto.getDisposalCount());
            Assertions.assertNotNull(dto.getTotalDisposalCount());
            Assertions.assertNotNull(dto.getDisposalRate());
            Assertions.assertNotNull(dto.getDisposalRatePct());

            log.info(
                    "직영점: {} | 폐기 유형: {} | 폐기 건수: {} | 전체 폐기 건수: {} | 비율: {} | 폐기율: {}%",
                    dto.getStoreName(),
                    dto.getDisposalType(),
                    dto.getDisposalCount(),
                    dto.getTotalDisposalCount(),
                    dto.getDisposalRate(),
                    dto.getDisposalRatePct()
            );
        });

        // 유형별 폐기 건수 합계 검증
        long totalCount = result.stream()
                .mapToLong(StoreDisposalTypeRateDTO::getDisposalCount)
                .sum();

        Assertions.assertEquals(
                result.get(0).getTotalDisposalCount().longValue(),
                totalCount
        );

        // 유형별 폐기 비율 합계 검증
        double totalRate = result.stream()
                .mapToDouble(StoreDisposalTypeRateDTO::getDisposalRate)
                .sum();

        Assertions.assertEquals(1.0, totalRate, 0.001);

        log.info("전체 폐기 건수: {}", totalCount);
        log.info("전체 폐기 비율: {}", totalRate);
    }

    @Test
    void 전체_폐기_유형별_비율_조회() {

        List<DisposalTypeRateDTO> result =
                disposalStatisticsService
                        .getDisposalTypeRates();

        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());

        result.forEach(dto -> {

            Assertions.assertNotNull(dto.getDisposalType());
            Assertions.assertNotNull(dto.getDisposalCount());
            Assertions.assertNotNull(dto.getTotalDisposalCount());
            Assertions.assertNotNull(dto.getDisposalRate());
            Assertions.assertNotNull(dto.getDisposalRatePct());

            log.info(
                    "폐기 유형: {} | 폐기 건수: {} | 전체 폐기 건수: {} | 비율: {} | 폐기율: {}%",
                    dto.getDisposalType(),
                    dto.getDisposalCount(),
                    dto.getTotalDisposalCount(),
                    dto.getDisposalRate(),
                    dto.getDisposalRatePct()
            );
        });

        // 유형별 폐기 건수 합계 검증
        long totalCount = result.stream()
                .mapToLong(DisposalTypeRateDTO::getDisposalCount)
                .sum();

        Assertions.assertEquals(
                result.get(0).getTotalDisposalCount().longValue(),
                totalCount
        );

        // 유형별 폐기 비율 합계 검증
        double totalRate = result.stream()
                .mapToDouble(DisposalTypeRateDTO::getDisposalRate)
                .sum();

        Assertions.assertEquals(1.0, totalRate, 0.001);

        log.info("전체 폐기 건수: {}", totalCount);
        log.info("전체 폐기 비율: {}", totalRate);
    }
}
