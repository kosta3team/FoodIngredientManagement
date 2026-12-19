package kr.swdl.foodingredientmanagement.ingredient.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Please explain the class!!
 *
 * @author : jungdayoung
 * @fileName : IngredientDetailResponseDTO
 * @since : 2026. 11. 29.
 */
@Data
@Builder
public class IngredientDetailResponseDTO {
    // 기본 식재료 정보
    private Long ingredientId;
    private String ingredientName;
    private String majorCategoryName;      // 대분류
    private String subCategoryName;        // 소분류
    private String orderUnit;              // 입고 단위
    private int capacity;                  // 용량
    private String capacityUnit;           // 용량 단위
    private String storageType;            // 보관유형

    // 공급 정보
    private int supplyPrice;               // 공급 단가
    private int supplyQuantity;            // 공급 수량

    // 보관 및 소비기한 정보
    private String managementMethod;       // 관리방식
    private int expirationPeriod;          // 유통기한(일)
    private int consumptionPeriod;         // 소비기한(일)
    private Integer summerConsumptionPeriod; // 여름 소비기한(일)

    // 기타 정보
    private String usableFlag;          // 사용가능여부 (Y / N)
    private LocalDateTime registAt;     // 등록/수정 일시
}

