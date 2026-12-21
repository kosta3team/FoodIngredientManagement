package kr.swdl.foodingredientmanagement.service;

import kr.swdl.foodingredientmanagement.disposal.service.DisposalService;
import kr.swdl.foodingredientmanagement.disposalcategory.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.inventory.service.InventoryService;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventorySearchRequestDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.HQInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryDetailResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.StoreInventoryListResponseDTO;
import kr.swdl.foodingredientmanagement.inventory.dto.InventoryDisposalRequestDTO;
import kr.swdl.foodingredientmanagement.security.dto.UserDTO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryListVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryOrderVO;
import kr.swdl.foodingredientmanagement.inventory.vo.InventoryUsageListVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@Slf4j
public class InventoryServiceTest {
    @Autowired
    private InventoryService inventoryService;
    @Autowired
    private DisposalService disposalService;
    @Autowired
    private DisposalCategoryService disposalCategoryService;

    // 테스트용 로그인 사용자
    private final UserDTO storeUser = UserDTO.builder().userId(5L).role("STORE").storeId(2L).build();   // 이홍대(홍대점)
    private final UserDTO hqUser = UserDTO.builder().userId(2L).role("HQ").build();                      // 김본사

    @Test
    public void 본사_전체_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getInventoryList();
        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertTrue(info.getCurrentQuantity() > 0);
            log.info("{}", info);
        }
    }

    @Test
    public void 본사_식재료명_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getInventoryList("불갈비", null, null, null, null, null);

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertEquals("불갈비 패티", info.getIngredientName());
            log.info("{}", info);
        }
    }

    @Test
    public void 본사_식재료명_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getInventoryList("999", null, null, null, null, null);
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 본사_직영점명_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getInventoryList(null, "대전둔산", null, null, null, null);

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertEquals("대전둔산직영점", info.getStoreName());
            log.info("{}", info);
        }
    }

    @Test
    public void 본사_직영점명_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getInventoryList(null, "없는직영점", null, null, null, null);
        Assertions.assertTrue(list.isEmpty());

    }

    @Test
    public void 본사_직영점명_공백_재고_목록_조회_성공() {
        List<InventoryListVO> all = inventoryService.getInventoryList();
        List<InventoryListVO> list = inventoryService.getInventoryList(null, "   ", null, null, null, null);

        Assertions.assertEquals(all.size(), list.size());
    }

    @Test
    public void 본사_입고일시_재고_목록_조회_성공() {
        LocalDate start = LocalDate.of(2026, 11, 1);
        LocalDate end = LocalDate.of(2026, 11, 30);

        List<InventoryListVO> list = inventoryService.getInventoryList(null, null, start, end, null, null);

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            LocalDateTime storeDate = info.getStoreAt();
            Assertions.assertFalse(storeDate.isBefore(start.atStartOfDay()));
            Assertions.assertFalse(storeDate.isAfter(end.atStartOfDay()));
            log.info("{}", info);
        }
    }

    @Test
    public void 본사_입고일시_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getInventoryList(
                null, null, LocalDate.of(2020, 1, 1), LocalDate.of(2020, 1, 31), null, null);

        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 본사_사용기한_재고_목록_조회_성공() {
        LocalDate start = LocalDate.of(2026, 10, 3);
        LocalDate end = LocalDate.of(2026, 11, 16);

        List<InventoryListVO> list = inventoryService.getInventoryList(null, null, null, null, start, end);

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            LocalDateTime consumptionDate = info.getConsumptionAt();
            Assertions.assertFalse(consumptionDate.isBefore(start.atStartOfDay()));
            Assertions.assertFalse(consumptionDate.isAfter(end.atStartOfDay()));
            log.info("{}", info);
        }
    }

    @Test
    public void 본사_사용기한_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getInventoryList(null, null, null, null, LocalDate.of(2020, 1, 1), LocalDate.of(2020, 1, 31));

        Assertions.assertTrue(list.isEmpty());
    }


    @Test
    public void 직영점_전체_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(1L, null, null);

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertEquals("강남직영점", info.getStoreName());
            log.info("{}", info);
        }
    }

    @Test
    public void 직영점_전체_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(9999L, null, null);
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 직영점_분류_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(1L, "소스류", null);
        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertEquals("소스류", info.getSubCategoryName());
            log.info("{}", info);
        }
    }

    @Test
    public void 직영점_분류_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(1L, "실패실패", null);
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 직영점_분류_식재료명_재고_목록_조회_성공() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(6L, "육가공류", "불갈비 패티");

        Assertions.assertFalse(list.isEmpty());
        for (InventoryListVO info : list) {
            Assertions.assertEquals("육가공류", info.getSubCategoryName());
            Assertions.assertEquals("불갈비 패티", info.getIngredientName());
            log.info("{}", info);
        }
    }

    @Test
    public void 직영점_분류_식재료명_재고_목록_조회_실패() {
        List<InventoryListVO> list = inventoryService.getStoreInventoryList(5L, "육가공류", "불갈비 패티");
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 재고_상세_조회_성공() {
        InventoryListVO detail = inventoryService.getInventoryDetail(1L, 1L);

        Assertions.assertNotNull(detail);
        Assertions.assertEquals(1L, detail.getStoreId());
        Assertions.assertEquals(1L, detail.getIngredientId());
        log.info("{}", detail);
    }

    @Test
    public void 재고_상세_조회_실패() {
        InventoryListVO detail = inventoryService.getInventoryDetail(9999L, 9999L);
        Assertions.assertNull(detail);
    }


    @Test
    public void 재고_입고정보_조회_성공() {
        InventoryOrderVO order = inventoryService.getInventoryOrder(1L);
        Assertions.assertNotNull(order);
        Assertions.assertEquals(1L, order.getOrderDetailId());
        log.info("{}", order);
    }

    @Test
    public void 재고_입고정보_조회_실패() {
        InventoryOrderVO order = inventoryService.getInventoryOrder(9999L);
        Assertions.assertNull(order);
    }

    @Test
    public void 재고_사용이력_조회_성공() {
        List<InventoryUsageListVO> list = inventoryService.getInventoryUsageList(8L, 14L);
        Assertions.assertFalse(list.isEmpty());
        for (InventoryUsageListVO info : list) {
            Assertions.assertTrue(info.getUsageQuantity() > 0);
            log.info("{}", info);
        }
    }

    @Test
    public void 재고_사용이력_조회_실패() {
        List<InventoryUsageListVO> list = inventoryService.getInventoryUsageList(5L, 14L);
        Assertions.assertTrue(list.isEmpty());
    }


    @Test
    public void 본사_재고_목록_검색_응답DTO_변환_성공() {
        HQInventorySearchRequestDTO request = new HQInventorySearchRequestDTO();
        request.setStoreName("강남");

        PageInfo<HQInventoryListResponseDTO> page = inventoryService.getHqInventoryList(request, 1);
        List<HQInventoryListResponseDTO> list = page.getList();

        Assertions.assertFalse(list.isEmpty());
        for (HQInventoryListResponseDTO info : list) {
            Assertions.assertTrue(info.getStoreName().contains("강남"));
            Assertions.assertNotNull(info.getStoreAt());
        }
    }

    @Test
    public void 본사_재고_목록_페이징_조회_성공() {
        PageInfo<HQInventoryListResponseDTO> page =
                inventoryService.getHqInventoryList(new HQInventorySearchRequestDTO(), 1);

        Assertions.assertEquals(10, page.getList().size());
        Assertions.assertTrue(page.getTotal() > 10);
        log.info("전체 {}건 / {}페이지", page.getTotal(), page.getPages());
    }

    @Test
    public void 본사_재고_목록_검색_응답DTO_변환_실패() {
        HQInventorySearchRequestDTO request = new HQInventorySearchRequestDTO();
        request.setStoreName("없는직영점");

        PageInfo<HQInventoryListResponseDTO> page = inventoryService.getHqInventoryList(request, 1);
        List<HQInventoryListResponseDTO> list = page.getList();

        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 재고_분류_목록_조회_성공() {
        List<String> list = inventoryService.getSubCategoryList();

        Assertions.assertFalse(list.isEmpty());
        Assertions.assertTrue(list.contains("육가공류"));
        Assertions.assertEquals(list.size(), list.stream().distinct().count());   // 중복 없음
        log.info("{}", list);
    }

    @Test
    public void 직영점_재고_목록_페이징_조회_성공() {
        PageInfo<StoreInventoryListResponseDTO> page =
                inventoryService.getStoreInventoryList(2L, new StoreInventorySearchRequestDTO(), 1);

        Assertions.assertEquals(10, page.getList().size());
        Assertions.assertTrue(page.getPages() >= 2);
        log.info("전체 {}건 / {}페이지", page.getTotal(), page.getPages());
    }

    @Test
    public void 직영점_재고_상세_조회_성공() {
        StoreInventoryDetailResponseDTO detail = inventoryService.getStoreInventoryDetail(2L, 1L);
        Assertions.assertNotNull(detail);
        log.info("{}", detail);
    }

    @Test
    public void 직영점_재고_상세_조회_실패() {
        StoreInventoryDetailResponseDTO detail = inventoryService.getStoreInventoryDetail(2L, 99999L);
        Assertions.assertNull(detail);
    }



    @Test
    public void 폐기유형_목록_조회_성공() {
        Assertions.assertTrue(disposalCategoryService.getDisposalTypes().contains("위생(변질)"));
    }

    @Test
    public void 직영점_폐기요청_실패_다른매장_입고건() {
        InventoryDisposalRequestDTO request = new InventoryDisposalRequestDTO();
        request.setIngredientId(3L);
        request.setOrderDetailId(99999L);   // 우리 매장 목록에 없는 입고 건
        Assertions.assertThrows(IllegalArgumentException.class, () -> disposalService.addStoreDisposal(storeUser, request));
    }

    @Test
    public void 직영점_폐기요청_실패_직접입력_사유없음() {
        Long orderDetailId = inventoryService.getInventoryBatchList(2L, 3L).get(0).getOrderDetailId();

        InventoryDisposalRequestDTO request = new InventoryDisposalRequestDTO();
        request.setIngredientId(3L);
        request.setOrderDetailId(orderDetailId);
        request.setDisposalReason("직접 입력");
        request.setDisposalDetailReason("   ");

        Assertions.assertThrows(IllegalArgumentException.class, () -> disposalService.addStoreDisposal(storeUser, request));
    }

    @Test
    public void 본사_폐기등록_실패_직영점없음() {
        InventoryDisposalRequestDTO request = new InventoryDisposalRequestDTO();
        request.setIngredientId(3L);
        request.setOrderDetailId(1L);
        Assertions.assertThrows(IllegalArgumentException.class, () -> disposalService.addHqDisposal(hqUser, request));
    }

    @Test
    public void 본사_폐기등록_실패_다른매장_입고건() {
        Long orderDetailId = inventoryService.getInventoryBatchList(2L, 3L).get(0).getOrderDetailId();

        InventoryDisposalRequestDTO request = new InventoryDisposalRequestDTO();
        request.setStoreId(1L);
        request.setIngredientId(3L);
        request.setOrderDetailId(orderDetailId);
        Assertions.assertThrows(IllegalArgumentException.class, () -> disposalService.addHqDisposal(hqUser, request));
    }
}

