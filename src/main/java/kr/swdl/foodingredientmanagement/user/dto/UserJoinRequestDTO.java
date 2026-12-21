package kr.swdl.foodingredientmanagement.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserJoinRequestDTO {
    private String email;
    private String password;
    private String userName;
    private String role;
}
