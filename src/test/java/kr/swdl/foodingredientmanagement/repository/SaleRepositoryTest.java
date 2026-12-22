package kr.swdl.foodingredientmanagement.repository;

import kr.swdl.foodingredientmanagement.sale.repository.SaleRepository;
import kr.swdl.foodingredientmanagement.sale.vo.SaleDetailVO;
import kr.swdl.foodingredientmanagement.sale.vo.SaleListVO;
import kr.swdl.foodingredientmanagement.sale.vo.SaleSummaryVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Slf4j
public class SaleRepositoryTest {
    @Autowired
    SaleRepository saleRepository;

    private void print(SaleListVO vo) {
        log.info("판매번호: {} / 판매일시: {} / 직영점: {} / 메뉴: {} 외 {}건 / 총수량: {} / 총금액: {}",
                vo.getSaleId(), vo.getSaleAt(), vo.getStoreName(), vo.getMenuName(),
                vo.getMenuCount() - 1, vo.getTotalQuantity(), vo.getTotalPrice());
    }


    @Test
    void 본사_전체_판매_목록_조회() {
        List<SaleListVO> list = saleRepository.getSaleList(null, null, null, null);

        assertThat(list).isNotEmpty();
        list.forEach(this::print);

        for (int i = 1; i < list.size(); i++) {
            assertThat(list.get(i - 1).getSaleAt()).isAfterOrEqualTo(list.get(i).getSaleAt());
        }
    }

    @Test
    void 본사_직영점명_판매_목록_조회() {
        List<SaleListVO> list = saleRepository.getSaleList(null, "광주충장", null, null);

        assertThat(list).isNotEmpty();
        list.forEach(this::print);
        assertThat(list).allMatch(vo -> vo.getStoreName().contains("광주충장"));
    }

    @Test
    void 본사_판매일_기간_판매_목록_조회() {
        LocalDate day = LocalDate.of(2026, 12, 21);
        List<SaleListVO> list = saleRepository.getSaleList(null, null, day, day);

        assertThat(list).isNotEmpty();
        list.forEach(this::print);

        assertThat(list).allMatch(vo -> vo.getSaleAt().toLocalDate().equals(day));
    }

    @Test
    void 직영점_판매_목록_조회() {
        List<SaleListVO> list = saleRepository.getSaleList(6L, null, null, null);

        assertThat(list).isNotEmpty();
        list.forEach(this::print);

        assertThat(list).hasSize(7);
        assertThat(list).allMatch(vo -> vo.getStoreName().equals("대전둔산직영점"));
    }

    @Test
    void 판매_목록_메뉴_요약_값_확인() {

        SaleListVO vo = saleRepository.getSaleList(6L, null, LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 21))
                .stream().filter(s -> s.getSaleId() == 43L).findFirst().orElseThrow();

        assertThat(vo.getMenuName()).isEqualTo("불갈비버거");
        assertThat(vo.getMenuCount()).isEqualTo(2);
        assertThat(vo.getTotalQuantity()).isEqualTo(6);
        assertThat(vo.getTotalPrice()).isEqualTo(35000);
    }

    @Test
    void 조건에_맞는_판매가_없으면_빈_목록() {
        List<SaleListVO> list = saleRepository.getSaleList(null, "없는직영점", null, null);

        assertThat(list).isEmpty();
    }



    @Test
    void 본사_판매_요약_조회() {
        SaleSummaryVO summary = saleRepository.getSaleSummary(null);

        log.info("오늘 금액: {} / 이번달 금액: {} / 오늘 건수: {} / 이번달 건수: {}",
                summary.getTodayPrice(), summary.getMonthPrice(), summary.getTodayCount(), summary.getMonthCount());

        assertThat(summary).isNotNull();

        assertThat(summary.getTodayPrice()).isLessThanOrEqualTo(summary.getMonthPrice());
        assertThat(summary.getTodayCount()).isLessThanOrEqualTo(summary.getMonthCount());
    }

    @Test
    void 직영점_판매_요약은_본사_전체_이하() {
        SaleSummaryVO all = saleRepository.getSaleSummary(null);
        SaleSummaryVO store = saleRepository.getSaleSummary(6L);

        log.info("전체 이번달 건수: {} / 6번 직영점 이번달 건수: {}", all.getMonthCount(), store.getMonthCount());

        assertThat(store.getMonthPrice()).isLessThanOrEqualTo(all.getMonthPrice());
        assertThat(store.getMonthCount()).isLessThanOrEqualTo(all.getMonthCount());
    }

    @Test
    void 판매가_없는_직영점_요약은_0() {

        SaleSummaryVO summary = saleRepository.getSaleSummary(999999L);

        assertThat(summary.getTodayPrice()).isZero();
        assertThat(summary.getMonthPrice()).isZero();
        assertThat(summary.getTodayCount()).isZero();
        assertThat(summary.getMonthCount()).isZero();
    }



    @Test
    void 판매_상세_조회() {
        List<SaleDetailVO> details = saleRepository.getSaleDetails(43L);

        assertThat(details).hasSize(2);
        details.forEach(d -> log.info("메뉴: {} / 수량: {} / 단가: {} / 금액: {}",
                d.getMenuName(), d.getSaleQuantity(), d.getSalePrice(), d.getAmount()));

        assertThat(details.get(0).getMenuName()).isEqualTo("불갈비버거");
        assertThat(details.get(0).getAmount()).isEqualTo(15800);
        assertThat(details.get(1).getMenuName()).isEqualTo("양상추샐러드");
        assertThat(details.get(1).getAmount()).isEqualTo(19200);
    }

    @Test
    void 판매_상세_금액_합계는_판매_총금액과_같다() {
        List<SaleDetailVO> details = saleRepository.getSaleDetails(43L);

        int sum = details.stream().mapToInt(SaleDetailVO::getAmount).sum();
        assertThat(sum).isEqualTo(35000);
    }

    @Test
    void 없는_판매번호_상세는_빈_목록() {
        assertThat(saleRepository.getSaleDetails(999999L)).isEmpty();
    }
}
