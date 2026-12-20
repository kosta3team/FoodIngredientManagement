package kr.swdl.foodingredientmanagement.disposalcategory.controller;

import kr.swdl.foodingredientmanagement.disposalcategory.service.DisposalCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class DisposalCategoryController {
    private final DisposalCategoryService disposalCategoryService;

    @GetMapping("/disposalTypeList")
    public ResponseEntity<?> getDisposalTypeList() {
        return ResponseEntity.ok().body(disposalCategoryService.getDisposalTypes());
    }
}
