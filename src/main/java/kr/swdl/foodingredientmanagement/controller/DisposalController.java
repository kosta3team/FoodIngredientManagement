package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.dto.UserDTO;
import kr.swdl.foodingredientmanagement.security.util.AuthUser;
import kr.swdl.foodingredientmanagement.service.DisposalCategoryService;
import kr.swdl.foodingredientmanagement.service.DisposalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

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
