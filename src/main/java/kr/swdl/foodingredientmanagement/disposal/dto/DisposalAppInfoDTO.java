package kr.swdl.foodingredientmanagement.disposal.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Data
@Builder
public class DisposalAppInfoDTO {
    private Long disposalAppInfoId;
    private Long appUserId;
    private LocalDateTime checkAt;
    private Long checkUserId;
    private MultipartFile disposalImg;
//    private String disposalImg;
    private Long disposalId;
}
