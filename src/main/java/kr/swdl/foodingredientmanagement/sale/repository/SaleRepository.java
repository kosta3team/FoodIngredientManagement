package kr.swdl.foodingredientmanagement.sale.repository;

import kr.swdl.foodingredientmanagement.sale.vo.SaleDetailVO;
import kr.swdl.foodingredientmanagement.sale.vo.SaleListVO;
import kr.swdl.foodingredientmanagement.sale.vo.SaleSummaryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface SaleRepository {
    // 1. 판매 목록 조회
    //    직영점: storeId 로 자기 매장만 / 본사: storeId 없이 storeName 으로 검색
    List<SaleListVO> getSaleList(@Param("storeId") Long storeId,
                                 @Param("storeName") String storeName,
                                 @Param("startDate") LocalDate startDate,
                                 @Param("endDate") LocalDate endDate);

    // 2. 판매 요약 (오늘/이번달 금액·건수)
    //    직영점: storeId 로 자기 매장 / 본사: storeId 를 null 로 주면 전체
    SaleSummaryVO getSaleSummary(@Param("storeId") Long storeId);

    // 3. 판매 상세 조회 (메뉴별)
    List<SaleDetailVO> getSaleDetails(@Param("saleId") Long saleId);
}
