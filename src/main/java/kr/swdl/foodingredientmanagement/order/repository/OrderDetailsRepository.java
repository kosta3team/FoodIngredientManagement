package kr.swdl.foodingredientmanagement.order.repository;

import kr.swdl.foodingredientmanagement.order.dto.OrderStatusCountDTO;
import kr.swdl.foodingredientmanagement.order.vo.OrderDetailDateUpdateVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderDetailListVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderInfoVO;
import kr.swdl.foodingredientmanagement.order.vo.OrderStatusVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderDetailsRepository {
    int addOrderDetail(InventoryVO detailVO);

    OrderStatusCountDTO countOrderStatus();

    List<OrderDetailListVO> selectOrderDetailList(
            @Param("orderId") Long orderId
    );

    int updateOrderTotalPrice(@Param("orderId") Long orderId);

    int countOrderDetails(@Param("orderId") Long orderId);

    int approveOrderDetail(
            @Param("orderDetailId") Long orderDetailId);

    int rejectOrderDetail(
            @Param("orderDetailId") Long orderDetailId,
            @Param("rejectReason") String rejectReason
    );

    int updateOrderDetailStatus(OrderStatusVO vo);

    OrderInfoVO selectOrderInfoByOrderId(
            @Param("orderId") Long orderId
    );

    List<String> getOrderDetailStatuses(
            @Param("orderId") Long orderId
    );

    List<Map<String, Object>> getOrderDetailItems(@Param("orderId") Long orderId,
                                                  @Param("storeId") Long storeId
    );

    int updateIngredientStock(
            @Param("ingredientId") Long ingredientId,
            @Param("orderQuantity") int orderQuantity
    );
    int updateOrderDetailsDates(OrderDetailDateUpdateVO vo);
}
