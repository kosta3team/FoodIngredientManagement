package kr.swdl.foodingredientmanagement.disposalappinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class DisposalAppInfos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long disposalAppInfoId;
    private Long appUserId;
    private LocalDateTime checkAt;
    private Long checkUserId;
    private String disposalImg;
    private Long disposalId;
}
