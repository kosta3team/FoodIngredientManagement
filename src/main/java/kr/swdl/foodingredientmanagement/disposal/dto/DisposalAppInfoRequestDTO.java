package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class DisposalAppInfoRequestDTO {
    private MultipartFile disposalImg;
}
