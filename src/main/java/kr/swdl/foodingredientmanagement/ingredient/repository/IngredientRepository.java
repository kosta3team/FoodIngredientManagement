package kr.swdl.foodingredientmanagement.ingredient.repository;


import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientDetailDTO;
import kr.swdl.foodingredientmanagement.ingredient.dto.IngredientInsertDTO;
import kr.swdl.foodingredientmanagement.ingredient.vo.IngredientListVO;
import kr.swdl.foodingredientmanagement.ingredient.vo.IngredientVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IngredientRepository {
    // 1. 식재료 목록 조회 (본사)
    //      목록 전체 조회
    List<IngredientListVO> getIngredientList();

    //      분류로 목록 조회
    //      보관유형 목록 조회
    //      식재료명 목록 조회
    //      식재료명 + 분류 목록 조회
    //      식재료명 + 보관유형 목록 조회
    List<IngredientListVO> getIngredientList(
                        @Param("storageType") String storageType,
                        @Param("subCategoryName") String subCategoryName,
                        @Param("ingredientName") String ingredientName
    );

    // 2. 식재료 상세 조회 (본사)
    IngredientDetailDTO findIngredientDetail(@Param("ingredientId")Long ingredientId);

    // 3. 식재료 정보 등록 (본사)
    int addIngredientDetail(IngredientInsertDTO ingredientInsertDTO);

    // 4. 식재료 정보 수정 (본사)
    int updateIngredientDetail(IngredientInsertDTO ingredientInsertDTO);

    // 4. 식재료 정보 삭제 (본사)
    int deleteIngredientDetail(@Param("ids") List<Long> ids);

    IngredientVO findIngredientById(Long ingredientId);

    // 분류 드롭다운 목록
    List<String> getSubCategoryList();

    // 보관유형 드롭다운 목록
    List<String> getStorageTypeList();

    // 선택 식재료 사용 안 함 처리
    int updateIngredientUnusable(@Param("ids") List<Long> ids);
}
