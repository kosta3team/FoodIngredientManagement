package kr.swdl.foodingredientmanagement.disposalstatics.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainPageController {

    // 화면만 반환하고, 데이터는 index.js 에서 MainPageRestController 를 통해 조회한다.
    @GetMapping
    public String mainPage() {
        return "index";
    }
}
