package kr.swdl.foodingredientmanagement.user.controller;

import kr.swdl.foodingredientmanagement.controller.request.UserJoinRequestDTO;
import kr.swdl.foodingredientmanagement.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/join")
    public String joinForm() {
        return "user/join";
    }

    @PostMapping("/join")
    public String join(UserJoinRequestDTO request) {

        try {
            userService.join(request);
            return "redirect:/loginView?joinSuccess=true";
        } catch (IllegalArgumentException e) {
            return "redirect:/join?error=true";
        }
    }

}
