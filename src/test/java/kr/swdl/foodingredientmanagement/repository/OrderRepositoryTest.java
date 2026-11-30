package kr.swdl.foodingredientmanagement.repository;

import kr.swdl.foodingredientmanagement.repository.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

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
