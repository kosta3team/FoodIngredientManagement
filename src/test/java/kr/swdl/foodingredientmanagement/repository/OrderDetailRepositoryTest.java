package kr.swdl.foodingredientmanagement.repository;

import kr.swdl.foodingredientmanagement.repository.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import kr.swdl.foodingredientmanagement.dto.OrderStatusCountDTO;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class OrderDetailRepositoryTest {

    @Autowired
    private OrderDetailsRepository orderDetailsRepository;

    @Test
    void 발주_상태_전체_조회(){
        OrderStatusCountDTO result = orderDetailsRepository.countOrderStatus();

        log.info("대기 : {}", result.getWaitingCount());
        log.info("승인 : {}", result.getApprovedCount());
        log.info("거절 : {}", result.getRejectedCount());

        assertThat(result).isNotNull();
    }

    @Test
    void 발주번호별_품목내역_조회() {

        Long orderId = 9L;
        Long storeId = 2L;

        log.info("===== 발주 품목 내역 조회 테스트 =====");
        log.info("테스트 발주번호: {}", orderId);
        log.info("테스트 매장 ID: {}", storeId);

        List<Map<String, Object>> result =
                orderDetailsRepository.getOrderDetailItems(orderId, storeId);

        assertNotNull(result, "조회 결과는 null이면 안 됩니다.");

        log.info("조회된 품목 개수: {}", result.size());

        for (Map<String, Object> item : result) {
            log.info("조회 품목: {}", item);

            assertNotNull(item.get("ingredientName"));
            assertNotNull(item.get("orderQuantity"));
            assertNotNull(item.get("orderUnit"));
            assertNotNull(item.get("supplyPrice"));
            assertNotNull(item.get("orderPrice"));
            assertNotNull(item.get("userName"));
        }

        assertTrue(result.size() > 0, "발주 품목이 최소 1개 이상 조회되어야 합니다.");

        log.info("===== 발주 품목 내역 조회 테스트 종료 =====");
    }

    @Test
    void 발주_상세_승인(){
        int result = orderDetailsRepository.approveOrderDetail(34L);
        log.info("승인 처리 결과 : {}",result);
        assertEquals(1, result);
    }

    @Test
    void 발주_상세_거절_(){
        int result = orderDetailsRepository.rejectOrderDetail(
                34L,"박스가 비에 젖어 상태불량"
        );
        log.info("거절 처리 결과 : {}", result);
        assertEquals(1, result);
    }

    @Test
    void 직영점_입고_제조_변경() {

        OrderDetailDateUpdateVO vo = OrderDetailDateUpdateVO.builder()
                .orderDetailId(1L)
                .manufactureAt(Timestamp.valueOf("2026-11-28 10:00:00"))
                .storeAt(Timestamp.valueOf("2026-11-29 10:00:00"))
                .storeId(1L)
                .build();

        int result = orderDetailsRepository.updateOrderDetailsDates(vo);

        log.info("수정 결과: {}", result);
        log.info("발주 상세 번호: {}", vo.getOrderDetailId());
        log.info("제조일자: {}", vo.getManufactureAt());
        log.info("입고일자: {}", vo.getStoreAt());
        log.info("매장 ID: {}", vo.getStoreId());

        assertEquals(1, result);
    }

    @Test
    void 동일한_발주상세_동시승인_테스트() throws Exception {

        Long orderDetailId = 35L; // 실제 대기 상태인 테스트 데이터 ID로 변경

        ExecutorService executor = Executors.newFixedThreadPool(2);

        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);

        Callable<Integer> approvalTask = () -> {
            ready.countDown();

            // 두 스레드가 동시에 시작할 수 있도록 대기
            start.await();

            return orderDetailsRepository.approveOrderDetail(orderDetailId);
        };

        Future<Integer> futureA = executor.submit(approvalTask);
        Future<Integer> futureB = executor.submit(approvalTask);

        // 두 스레드 모두 준비 완료까지 대기
        ready.await();

        // 두 승인 요청 동시 시작
        start.countDown();

        int resultA = futureA.get();
        int resultB = futureB.get();

        executor.shutdown();

        log.info("요청 A 승인 결과 : {}", resultA);
        log.info("요청 B 승인 결과 : {}", resultB);
        log.info("총 변경 행 수 : {}", resultA + resultB);

        assertEquals(1, resultA + resultB);
    }

    @Test
    void 발주번호로_발주_기본정보_조회() {

        Long orderId = 3L;

        OrderInfoVO result =
                orderDetailsRepository.selectOrderInfoByOrderId(orderId);

        log.info("발주 기본정보 조회 결과: {}", result);

        assertNotNull(result);
        assertEquals(orderId, result.getOrderId());
    }
}
