package kr.swdl.foodingredientmanagement.repository;

import kr.swdl.foodingredientmanagement.order.repository.OrderDetailsRepository;
import kr.swdl.foodingredientmanagement.order.repository.OrderRepository;
import kr.swdl.foodingredientmanagement.order.dto.OrderStatusCountDTO;
import kr.swdl.foodingredientmanagement.order.vo.OrderDetailDateUpdateVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderDetailVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderInfoVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderListVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderProgressVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderStatusVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailsRepository orderDetailsRepository;

    @Test
    void 발주_등록(){
        OrderVO orderVO = OrderVO.builder()
                .userId(1L)
                .storeId(1L)
                .build();

        int result = orderRepository.addOrder(orderVO);

        log.info("등록 결과: {}", result);
        log.info("생성된 발주 번호: {}", orderVO.getOrderId());

        assertEquals(1, result);
        assertNotNull(orderVO.getOrderId());
    }

    @Test
    void 발주_상태_전체_조회(){
        OrderStatusCountDTO result = orderDetailsRepository.countOrderStatus();

        log.info("대기 : {}", result.getWaitingCount());
        log.info("승인 : {}", result.getApprovedCount());
        log.info("거절 : {}", result.getRejectedCount());

        assertThat(result).isNotNull();
    }

//    @Test
//    void 발주_목록_조회() {
//
//        List<OrderRequestDTO> result =
////                mbOrderRepository.findOrderList("2026-11-01","2026-11-11","order","",2L, dateType);
//        for (OrderRequestDTO order : result) {
//            log.info("발주번호: {}", order.getOrderId());
//            log.info("매장명: {}", order.getStoreName());
//            log.info("대표 식자재: {}", order.getFirstIngredientName());
//            log.info("식자재 종류 수: {}", order.getIngredientCount());
//            log.info("총 발주 금액: {}", order.getTotalPrice());
//            log.info("입고일: {}", order.getStoreAt());
//        }
//        assertThat(result).isNotEmpty();
//    }

    @Test
    void 발주_상태_조회() {

        List<OrderStatusVO> result =
                orderRepository.getOrderStatusList();

        log.info("조회 결과 개수: {}", result.size());

        for (int i = 0; i < result.size(); i++) {

            OrderStatusVO status = result.get(i);

            if (status == null) {
                log.error("조회 결과 {}번째 객체가 null입니다.", i);
                continue;
            }

            log.info("발주번호: {}, 발주상세번호: {}, 발주상태: {}",
                    status.getOrderId(),
                    status.getOrderDetailId(),
                    status.getOrderStatus());
        }
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

//    @Test
//    void 발주_전체_조회() {
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        null, null, null, null, null,
//                        dateType);
//
//        assertNotNull(result);
//        assertFalse(result.isEmpty());
//    }

    @Test
    void 직영점_발주_요청_조회() {
        List<OrderListVO> result =
                orderRepository.getOrderDetail(
                        1L,
                        "2026-11-01 00:00:00",
                        "2026-11-11 00:00:00",
                        "ORDER"
                );

        log.info("조회 결과: {}", result);

        assertNotNull(result);

        for (OrderListVO dto : result) {
            assertNotNull(dto.getOrderId());
            assertNotNull(dto.getOrderAt());

            log.info("발주번호: {}", dto.getOrderId());
            log.info("발주일: {}", dto.getOrderAt());
            log.info("식재료: {}", dto.getIngredientName());
            log.info("식재료 종류 수: {}", dto.getIngredientCount());
            log.info("총 가격: {}", dto.getTotalPrice());
            log.info("발주 상태: {}", dto.getOrderStatus());
            log.info("입고일: {}", dto.getStoreAt());
        }
    }

//    @Test
//    void 발주일_기준_날짜_검색() {
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        "2026-11-01",
//                        "2026-11-12",
//                        null,
//                        null,
//                        null,
//                        dateType);
//        for (int i = 0; i < result.size(); i++) {
//
//            OrderRequestDTO order = result.get(i);
//            Timestamp orderAt = order.getOrderAt();
//
//            log.info("발주번호: {}, 발주일: {}",
//                    order.getOrderId(), orderAt);
//
//            Timestamp startDate =
//                    Timestamp.valueOf("2026-11-01 00:00:00");
//
//            Timestamp endDate =
//                    Timestamp.valueOf("2026-11-13 00:00:00");
//        }
//
//        assertNotNull(result);
//        assertFalse(result.isEmpty());
//
//    }
//    @Test
//    void 대기_발주_목록_조회(){
//        List<OrderRequestDTO> result = mbOrderRepository.findOrderList(
//                null,       // startDate
//                null,       // endDate
//                "대기",     // orderStatus
//                null,       // storeName
//                null,        // orderId
//                dateType);
//
//        log.info("대기 발주 조회 결과: {}", result);
//
//        assertNotNull(result);
//
//        for (OrderRequestDTO dto : result) {
//            assertNotNull(dto.getOrderId());
//            assertNotNull(dto.getOrderAt());
//            assertNotNull(dto.getStoreName());
//
//            log.info("발주번호: {}", dto.getOrderId());
//            log.info("매장명: {}", dto.getStoreName());
//            log.info("식재료 요약: {}", dto.getFirstIngredientName());
//            log.info("식재료 종류: {}", dto.getIngredientCount());
//            log.info("총금액: {}", dto.getTotalPrice());
//            log.info("입고일: {}", dto.getStoreAt());
//        }
//    }
//
//
//    @Test
//    void 발주_상태_검색() {
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        null, null, "대기", null, null,
//                        dateType);
//
//        assertNotNull(result);
//    }
//
//    @Test
//    void 발주_직영점명_검색() {
//
//        String keyword = "대";
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        null, null, null, keyword, null,
//                        dateType);
//
//        assertNotNull(result);
//    }
//
//    @Test
//    void 발주_번호_검색() {
//
//        Long orderId = 1L;
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        null, null, null, null, orderId,
//                        dateType);
//
//        assertEquals(1, result.size());
//        assertEquals(orderId, result.get(0).getOrderId());
//    }
//
//    @Test
//        void 발주_여러_조건_동시_검색() {
//
//        List<OrderRequestDTO> result =
//                mbOrderRepository.findOrderList(
//                        "2026-11-01",
//                        "2026-11-12",
//                        "대기",
//                        "대",
//                        null,
//                        dateType);
//
//        log.info("여러 조건 동시 검색 결과 :{}",result);
//        assertNotNull(result);
//    }

    @Test
    void 발주_기본_정보_조회(){

        List<OrderInfoVO> result =
                orderRepository.selectOrderInfo();

        for (OrderInfoVO detail : result){
            log.info("발주번호 {}", detail.getOrderId() + "의 정보 ");
            log.info("발주일시 : {}", detail.getOrderAt());
            log.info("직영점명 : {}", detail.getStoreName());
            log.info("상태는 디테일에서 처리");
            log.info("처리일시 : {}", detail.getAppAt());
            log.info("입고일시 : {}", detail.getStoreAt());
            log.info("총발주금액 : {}", detail.getTotalPrice());
            log.info("승인담당자 : {}", detail.getUserName());
            log.info("-----------------------------------------");
        }
        assertNotNull(result);
    }

//    @Test
//    void 발주_상세_품목_조회() {
//
//        Long orderId = 3L;
//
//        List<OrderDetailVO> result =
//                mbOrderRepository.selectOrderDetailList(orderId);
//        for (OrderDetailVO detail : result) {
//            log.info("발주번호 "+ orderId+ "의 정보 ");
//            log.info("식자재명: {}", detail.getIngredientName());
//            log.info("발주 수량: {}", detail.getOrderQuantity());
//            log.info("발주 단위: {}", detail.getOrderUnit());
//            log.info("공급 가격: {}", detail.getSupplyPrice());
//            log.info("발주 금액: {}", detail.getOrderPrice());
//            log.info("발주 상태: {}", detail.getOrderStatus());
//            log.info("거절 사유: {}", detail.getRejectReason());
//            log.info("-----------------------------------------");
//        }
//    }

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
                .manufactureAt(LocalDateTime.of(2026,11,28,10,00,00))
                .storeAt(LocalDateTime.of(2026,11,29,10,00,00))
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
    void 본사직원_담당매장_발주목록_조회() {

        Long userId = 2L;

        List<OrderListVO> result =
                orderRepository.getOrderDetail(
                        userId, null, null, null
                );

        result.forEach(order ->
                log.info("발주번호: {}, 발주일: {}, 식재료: {}, 종류: {}, 금액: {}, 상태: {}",
                        order.getOrderId(),
                        order.getOrderAt(),
                        order.getIngredientName(),
                        order.getIngredientCount(),
                        order.getTotalPrice(),
                        order.getOrderStatus())
        );

        assertNotNull(result);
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

    @Test
    void 직영점별_발주_진행정보_조회() {

        Long storeId = 2L;

        List<OrderProgressVO> result =
                orderRepository.getOrderProgress(storeId);

        log.info("===== 직영점 발주 진행정보 테스트 =====");
        log.info("조회 직영점 ID: {}", storeId);

        assertNotNull(result);

        for (OrderProgressVO order : result) {
            log.info("발주번호: {}", order.getOrderId());
            log.info("발주상태: {}", order.getOrderStatus());
        }

        assertFalse(result.isEmpty());
    }


}
