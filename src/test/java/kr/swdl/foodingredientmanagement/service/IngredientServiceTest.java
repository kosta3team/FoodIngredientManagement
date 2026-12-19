package kr.swdl.foodingredientmanagement.service;

import kr.swdl.foodingredientmanagement.ingredient.service.IngredientService;
import com.github.pagehelper.PageInfo;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientAddRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDeleteRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDetailDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDetailResponseDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientInsertDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientListResponseDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientSearchRequestDTO;
import kr.swdl.foodingredientmanagement.ingredient.repository.IngredientRepository;
import kr.swdl.foodingredientmanagement.ingredient.vo.IngredientListVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
@Slf4j
public class IngredientServiceTest {

    @Autowired
    private IngredientRepository ingredientRepository;
    @Autowired
    private IngredientService ingredientService;

//
    @Test
    public void 식재료_목록_조회_성공() {
        List<IngredientListVO> list = ingredientRepository.getIngredientList("냉장", null, "치");
        Assertions.assertFalse(list.isEmpty());
        for (IngredientListVO info : list) {
            Assertions.assertEquals("냉장", info.getStorageType());
            log.info("{}", info);
        }
    }

    @Test
    public void 식재료_전체_목록_조회_성공() {
        List<IngredientListResponseDTO> list = ingredientService.getIngredientList(null, null, null);
        Assertions.assertFalse(list.isEmpty());
        Assertions.assertNotNull(list.get(0).getIngredientId());
    }

    @Test
    public void 식재료_목록조회_실패() {
        List<IngredientListVO> list = ingredientRepository.getIngredientList(null, null, "없음식재료명");
        Assertions.assertTrue(list.isEmpty());
    }
    @Test
    public void 식재료_상세_조회_성공() {
        Long ingredientId = Long.valueOf(1);


        IngredientDetailDTO detail = ingredientRepository.findIngredientDetail(ingredientId);
        if (detail == null) Assertions.fail();

        Assertions.assertEquals(ingredientId, detail.getIngredientId());
        log.info("{}", detail);
    }

    @Test
    public void 식재료_상세_조회_실패() {
        Long ingredientId = Long.valueOf(9999);

        IngredientDetailDTO detail = ingredientRepository.findIngredientDetail(ingredientId);
        Assertions.assertNull(detail);
    }

    @Test
    @Transactional
    public void 식재료_등록_성공() {
        IngredientInsertDTO dto = IngredientInsertDTO.builder()
                .ingredientName("테스트양상추")
                .majorCategoryName("채소류")
                .subCategoryName("잎채소")
                .storageType("냉장")
                .orderUnit("박스")
                .capacity(5000)
                .capacityUnit("g")
                .managementMethod("입고일")
                .consumptionPeriod(8)
                .summerConsumptionPeriod(8)
                .expirationPeriod(3)
                .supplyPrice(15000)
                .supplyQuantity(10)
                .build();


        if (dto.getIngredientName() == null || dto.getIngredientName().isBlank()) Assertions.fail();


        int result = ingredientRepository.addIngredientDetail(dto);
        Assertions.assertEquals(1, result);
        Assertions.assertNotNull(dto.getIngredientId());



        IngredientDetailDTO saved = ingredientRepository.findIngredientDetail(dto.getIngredientId());
        Assertions.assertEquals("테스트양상추", saved.getIngredientName());
        Assertions.assertEquals("Y", saved.getUsableFlag());
    }

    @Test
    @Transactional
    public void 식재료_등록_실패() {
        IngredientInsertDTO dto = IngredientInsertDTO.builder()
                .ingredientName(" ")
                .build();

        if (dto.getIngredientName() == null || dto.getIngredientName().isBlank()) {
            return;
        }
        Assertions.fail();
    }


    @Test
    @Transactional
    public void 식재료_수정_성공() {
        IngredientInsertDTO insertDTO = IngredientInsertDTO.builder()
                .ingredientName("테스트양상추")
                .majorCategoryName("채소류")
                .subCategoryName("잎채소")
                .storageType("냉장")
                .orderUnit("박스")
                .capacity(5000)
                .capacityUnit("g")
                .managementMethod("입고일")
                .consumptionPeriod(8)
                .summerConsumptionPeriod(8)
                .expirationPeriod(3)
                .supplyPrice(15000)

                .supplyQuantity(10)
                .build();
        ingredientRepository.addIngredientDetail(insertDTO);
        Long ingredientId = insertDTO.getIngredientId();

        if (ingredientRepository.findIngredientDetail(ingredientId) == null) Assertions.fail();


        IngredientInsertDTO updateDTO = IngredientInsertDTO.builder()
                .ingredientId(ingredientId)
                .ingredientName("테스트로메인")
                .supplyPrice(18000)
                .build();
        int result = ingredientRepository.updateIngredientDetail(updateDTO);
        Assertions.assertEquals(1, result);




        IngredientDetailDTO updated = ingredientRepository.findIngredientDetail(ingredientId);
        Assertions.assertEquals("테스트로메인", updated.getIngredientName());
        Assertions.assertEquals(18000, updated.getSupplyPrice());
        Assertions.assertEquals("냉장", updated.getStorageType());
    }

    @Test
    @Transactional
    public void 식재료_수정_실패() {
        Long ingredientId = Long.valueOf(9999);

        if (ingredientRepository.findIngredientDetail(ingredientId) == null) {
            return;
        }
        Assertions.fail();
    }

    @Test
    @Transactional
    public void 식재료_삭제_성공() {
        IngredientInsertDTO  ingredientInsertDTO1 = IngredientInsertDTO.builder()
                .ingredientName("테스트양상추1")
                .majorCategoryName("채소류")
                .subCategoryName("잎채소")
                .storageType("냉장")
                .orderUnit("박스")
                .capacity(5000)
                .capacityUnit("g")
                .managementMethod("입고일")
                .consumptionPeriod(8)
                .summerConsumptionPeriod(8)
                .expirationPeriod(3)
                .supplyPrice(15000)
                .supplyQuantity(10)
                .build();





        IngredientInsertDTO ingredientInsertDTO2 = IngredientInsertDTO.builder()
                .ingredientName("테스트양상추2")
                .majorCategoryName("채소류")
                .subCategoryName("잎채소")
                .storageType("냉장")
                .orderUnit("박스")
                .capacity(5000)
                .capacityUnit("g")
                .managementMethod("입고일")
                .consumptionPeriod(8)
                .summerConsumptionPeriod(8)
                .expirationPeriod(3)
                .supplyPrice(15000)
                .supplyQuantity(10)
                .build();
        ingredientRepository.addIngredientDetail(ingredientInsertDTO1);
        ingredientRepository.addIngredientDetail(ingredientInsertDTO2);

        List<Long> ids = List.of(ingredientInsertDTO1.getIngredientId(), ingredientInsertDTO2.getIngredientId());
        if (ids == null || ids.isEmpty()) Assertions.fail();

        int result = ingredientRepository.deleteIngredientDetail(ids);
        Assertions.assertEquals(2, result);

        Assertions.assertNull(ingredientRepository.findIngredientDetail(ingredientInsertDTO1.getIngredientId()));
        Assertions.assertNull(ingredientRepository.findIngredientDetail(ingredientInsertDTO2.getIngredientId()));
    }


    @Test
    @Transactional
    public void 식재료_삭제_실패() {
        List<Long> ids = List.of();

        if (ids == null || ids.isEmpty()) {
            return;
        }

        Assertions.fail();
    }

    @Test
    public void 식재료_분류_목록_조회_성공() {
        List<String> list = ingredientService.getSubCategoryList();
        Assertions.assertFalse(list.isEmpty());
        Assertions.assertTrue(list.contains("채소류"));
    }

    @Test
    public void 식재료_분류_검색_성공() {
        List<IngredientListResponseDTO> list = ingredientService.getIngredientList(null, "채소류", null);
        Assertions.assertFalse(list.isEmpty());
        for (IngredientListResponseDTO info : list) {
            Assertions.assertEquals("채소류", info.getSubCategoryName());
        } }


        @Test
        public void 식재료_보관유형_검색_성공() {
            List<IngredientListResponseDTO> list = ingredientService.getIngredientList("냉동", null, null);
            Assertions.assertFalse(list.isEmpty());
            for (IngredientListResponseDTO info : list) {
                Assertions.assertEquals("냉동", info.getStorageType());
            }
        }

        @Test
        public void 식재료_분류_보관유형_검색_성공() {
            List<IngredientListResponseDTO> list = ingredientService.getIngredientList("냉장", "채소류", null);
            for (IngredientListResponseDTO info : list) {
                Assertions.assertEquals("냉장", info.getStorageType());
                Assertions.assertEquals("채소류", info.getSubCategoryName());
            }
        }

    @Test
    public void 식재료_식재료명_검색_성공() {
        List<IngredientListResponseDTO> list = ingredientService.getIngredientList(null, null, "양");
        Assertions.assertFalse(list.isEmpty());
        for (IngredientListResponseDTO info : list) {
            Assertions.assertTrue(info.getIngredientName().contains("양"));
        }
    }

    @Test
    public void 식재료_식재료명_검색_실패() {
        List<IngredientListResponseDTO> list = ingredientService.getIngredientList(null, null, "없는식재료");
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    public void 식재료_전체조건_검색_성공() {
        List<IngredientListResponseDTO> list = ingredientService.getIngredientList("냉장", "채소류", "양");
        for (IngredientListResponseDTO info : list) {
            Assertions.assertEquals("냉장", info.getStorageType());
            Assertions.assertEquals("채소류", info.getSubCategoryName());
            Assertions.assertTrue(info.getIngredientName().contains("양"));
        }
    }

    @Test
    public void 식재료_목록_페이징_조회_성공() {
        PageInfo<IngredientListResponseDTO> page =
                ingredientService.getIngredientList(new IngredientSearchRequestDTO(), 1);

        Assertions.assertEquals(10, page.getList().size());
        Assertions.assertEquals((page.getTotal() + 9) / 10, page.getPages());
    }

    @Test
    public void 식재료_목록_검색_페이징_조회_성공() {
        IngredientSearchRequestDTO request = new IngredientSearchRequestDTO();
        request.setStorageType("냉장");

        PageInfo<IngredientListResponseDTO> page = ingredientService.getIngredientList(request, 2);
        Assertions.assertEquals(page.getTotal() - 10, page.getList().size());
        Assertions.assertEquals(2, page.getPageNum());
    }

    @Test
    public void 식재료_상세_화면_조회_성공() {
        IngredientDetailResponseDTO detail = ingredientService.getIngredientDetail(3L);
        Assertions.assertNotNull(detail);
        Assertions.assertEquals("양파", detail.getIngredientName());
        Assertions.assertEquals("Y", detail.getUsableFlag());
        Assertions.assertNotNull(detail.getRegistAt());
    }

    @Test
    public void 식재료_상세_화면_조회_실패() {
        Assertions.assertNull(ingredientService.getIngredientDetail(99999L));
    }


    @Test
    @Transactional
    public void 식재료_화면_등록_성공() {
        IngredientAddRequestDTO request = new IngredientAddRequestDTO();
        request.setIngredientName("테스트토마토");
        request.setMajorCategoryName("비가공식품");
        request.setSubCategoryName("채소류");
        request.setOrderUnit("박스");
        request.setCapacity(1000);
        request.setCapacityUnit("g");
        request.setStorageType("냉장");
        request.setExpirationPeriod(7);
        request.setManagementMethod("손질");
        request.setConsumptionPeriod(2);
        request.setSummerConsumptionPeriod(1);
        request.setSupplyPrice(15000);
        request.setSupplyQuantity(10);

        Long id = ingredientService.addIngredient(request);
        Assertions.assertNotNull(id);
        Assertions.assertEquals("테스트토마토", ingredientService.getIngredientDetail(id).getIngredientName());
    }

    @Test
    @Transactional
    public void 식재료_화면_등록_실패_식재료명없음() {
        IngredientAddRequestDTO request = new IngredientAddRequestDTO();
        Assertions.assertThrows(IllegalArgumentException.class, () -> ingredientService.addIngredient(request));
    }

    @Test
    public void 대분류별_소분류_조회_성공() {
        List<String> list = ingredientService.getSubCategoryListByMajor("비가공식품");
        Assertions.assertEquals(List.of("계란류", "채소류"), list);
    }

    @Test
    @Transactional
    public void 식재료_화면_등록_새소분류_성공() {
        IngredientAddRequestDTO request = 등록요청("테스트사과", "비가공식품", " 과일류 ");

        Long id = ingredientService.addIngredient(request);

        Assertions.assertEquals("과일류", ingredientService.getIngredientDetail(id).getSubCategoryName());
        Assertions.assertTrue(ingredientService.getSubCategoryListByMajor("비가공식품").contains("과일류"));
    }

    @Test
    @Transactional
    public void 식재료_화면_등록_기존소분류_중복추가안됨() {
        int before = ingredientService.getSubCategoryListByMajor("비가공식품").size();

        ingredientService.addIngredient(등록요청("테스트양파2", "비가공식품", "채소류"));

        Assertions.assertEquals(before, ingredientService.getSubCategoryListByMajor("비가공식품").size());
    }

    private IngredientAddRequestDTO 등록요청(String name, String major, String sub) {
        IngredientAddRequestDTO r = new IngredientAddRequestDTO();
        r.setIngredientName(name);
        r.setMajorCategoryName(major);
        r.setSubCategoryName(sub);
        r.setOrderUnit("박스");
        r.setCapacity(1000);
        r.setCapacityUnit("g");
        r.setStorageType("냉장");
        r.setExpirationPeriod(7);
        r.setManagementMethod("손질");
        r.setConsumptionPeriod(2);
        r.setSummerConsumptionPeriod(1);
        r.setSupplyPrice(15000);
        r.setSupplyQuantity(10);
        return r;
    }


    @Test
    @Transactional
    public void 식재료_화면_수정_성공() {
        IngredientAddRequestDTO request = 등록요청("수정된양파", "비가공식품", "채소류");
        request.setSupplyPrice(9999);

        ingredientService.updateIngredient(3L, request);

        IngredientDetailResponseDTO detail = ingredientService.getIngredientDetail(3L);
        Assertions.assertEquals("수정된양파", detail.getIngredientName());
        Assertions.assertEquals(9999, detail.getSupplyPrice());
    }

    @Test
    @Transactional
    public void 식재료_화면_수정_실패_없는식재료() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> ingredientService.updateIngredient(99999L, 등록요청("없음", "비가공식품", "채소류")));
    }


    @Test
    @Transactional
    public void 식재료_선택_삭제_성공() {
        IngredientDeleteRequestDTO request = new IngredientDeleteRequestDTO();
        request.setIngredientIds(List.of(3L));

        int count = ingredientService.deleteIngredients(request);

        Assertions.assertEquals(1, count);
        Assertions.assertEquals("N", ingredientService.getIngredientDetail(3L).getUsableFlag());
        Assertions.assertTrue(ingredientService.getIngredientList(null, null, "양파").stream()
                .noneMatch(i -> i.getIngredientId() == 3L));                                      
    }

    @Test
    public void 식재료_선택_삭제_실패_선택없음() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> ingredientService.deleteIngredients(new IngredientDeleteRequestDTO()));
    }


}
