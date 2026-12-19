package kr.swdl.foodingredientmanagement.security.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdatedTokenDTO {
    private String accessToken;
    private String refreshToken;
}
