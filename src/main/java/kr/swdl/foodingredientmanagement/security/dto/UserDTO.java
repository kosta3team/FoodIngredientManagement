package kr.swdl.foodingredientmanagement.security.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDTO {
    private Long userId;
    private String email;
    private String userName;
    private String role;
    private Long storeId;
}
