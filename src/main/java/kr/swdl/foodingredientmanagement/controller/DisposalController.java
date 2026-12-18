package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.service.DisposalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DisposalController {

    private final DisposalService disposalService;
    private final DisposalCategoryService disposalCategoryService;

    @GetMapping("/hq/disposalList")
    public String disposalList() {
        return "disposal/hqDisposalList";
    }

    @GetMapping("/store/disposalList")
    public String storeDisposalList() {
       return "disposal/storeDisposalList";
    }
}
