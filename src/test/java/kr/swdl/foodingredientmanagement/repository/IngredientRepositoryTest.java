package kr.swdl.foodingredientmanagement.repository;


import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDetailDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientInsertDTO;
import kr.swdl.foodingredientmanagement.ingredient.repository.IngredientRepository;
import kr.swdl.foodingredientmanagement.ingredient.vo.IngredientListVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Slf4j
public class IngredientRepositoryTest {
    @Autowired
    private IngredientRepository ingredientRepository;

    @Test
    void 식재료_전체_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList();
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }
    }

    @Test
    void 식재료_분류별_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList("냉장", null, null);
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }
    }

    @Test
    void 식재료_보관유형별_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList(null, "채소류", null);
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }

    }
    @Test
    void 식재료_식재료명_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList(null, null, "치");
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }
    }

    @Test
    void 식재료_식재료명_분류_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList(null, "유제품류", "치");
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }
    }

    @Test
    void 식재료_식재료명_보관유형_목록_조회(){
        List<IngredientListVO> list = ingredientRepository.getIngredientList("냉장", null, "치");
        assertThat(list).isNotEmpty();

        for (IngredientListVO ingredientListVO : list){
            log.info("식재료 명:  {}" , ingredientListVO.getIngredientName());
            log.info("분류 :  {}" , ingredientListVO.getSubCategoryName());
            log.info("용량 :  {}" , ingredientListVO.getCapacity());
            log.info("용량 단위 :  {}" , ingredientListVO.getCapacityUnit());
            log.info("보관 유형 :  {}" , ingredientListVO.getStorageType());
            log.info("단가:  {}" , ingredientListVO.getSupplyPrice());
        }
    }

    @Test
    void 식재료_상세_조회(){
        IngredientDetailDTO ingredientDetailDTO = ingredientRepository.findIngredientDetail(1L);
        assertThat(ingredientDetailDTO).isNotNull();
        assertThat(ingredientDetailDTO.getIngredientId()).isEqualTo(1L);

        log.info("상세: {}", ingredientDetailDTO);
    }


    @Test
    @Transactional
    void 식재료_등록() {
        IngredientInsertDTO dto = IngredientInsertDTO.builder()
                .ingredientName("양상추")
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

        int result = ingredientRepository.addIngredientDetail(dto);

        assertThat(result).isEqualTo(1);
        assertThat(dto.getIngredientId()).isNotNull();
        log.info("등록된 식재료 ID: {}", dto.getIngredientId());

        IngredientDetailDTO saved = ingredientRepository.findIngredientDetail(dto.getIngredientId());
        assertThat(saved).isNotNull();
        assertThat(saved.getIngredientName()).isEqualTo("양상추");
        assertThat(saved.getUsableFlag()).isEqualTo("Y");
    }

    @Test
    @Transactional
    void 식재료_수정() {
        IngredientInsertDTO ingredientInsertDTO = IngredientInsertDTO.builder()
                .ingredientId(1L)
                .ingredientName("로메인")
                .supplyPrice(18000)
                .build();

        int result = ingredientRepository.updateIngredientDetail(ingredientInsertDTO);
        assertThat(result).isEqualTo(1);

        IngredientDetailDTO updated = ingredientRepository.findIngredientDetail(1L);
        assertThat(updated.getIngredientName()).isEqualTo("로메인");
        assertThat(updated.getSupplyPrice()).isEqualTo(18000);
    }



    @Test
    @Transactional
    void 식재료_삭제() {
        IngredientInsertDTO ingredientInsertDTO = IngredientInsertDTO.builder()
                .ingredientId(1L)
                .ingredientName("로메")
                .supplyPrice(18000)
                .build();

        int result = ingredientRepository.updateIngredientDetail(ingredientInsertDTO);
        assertThat(result).isEqualTo(1);

        IngredientDetailDTO updated = ingredientRepository.findIngredientDetail(1L);
        assertThat(updated.getIngredientName()).isEqualTo("로메");
        assertThat(updated.getSupplyPrice()).isEqualTo(18000);
    }


    @Test
    @Transactional
    void 식재료_단일_삭제() {
        int result = ingredientRepository.deleteIngredientDetail(List.of(1L));

        assertThat(result).isEqualTo(1);
        assertThat(ingredientRepository.findIngredientDetail(1L)).isNull();
    }

    @Test
    @Transactional
    void 식재료_다중_삭제() {
        List<Long> ids = List.of(1L, 2L, 3L);

        int result = ingredientRepository.deleteIngredientDetail(ids);

        assertThat(result).isEqualTo(3);
        for (Long id : ids) {
            assertThat(ingredientRepository.findIngredientDetail(id)).isNull();
        }
    }

    @Test
    void 식재료_분류_목록_조회() {
        List<String> list = ingredientRepository.getSubCategoryList();

        assertThat(list).isNotEmpty();
        assertThat(list).contains("채소류");
        log.info("{}", list);
    }

    @Test
    void 식재료_보관유형_목록_조회() {
        List<String> list = ingredientRepository.getStorageTypeList();
        assertThat(list).containsExactly("냉동", "냉장", "실온");
    }
}
