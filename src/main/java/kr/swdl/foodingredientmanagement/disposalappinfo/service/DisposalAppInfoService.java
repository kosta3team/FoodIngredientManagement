package kr.swdl.foodingredientmanagement.disposalappinfo.service;

import kr.swdl.foodingredientmanagement.disposalappinfo.entity.DisposalAppInfos;
import kr.swdl.foodingredientmanagement.disposalappinfo.repository.DisposalAppInfosRepository;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.UpdateFailedException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DisposalAppInfoService {
    private final DisposalAppInfosRepository disposalAppInfosRepository;


    public void addDisposalAppInfo(Long appUserId, Long disposalId) {
        disposalAppInfosRepository.save(DisposalAppInfos.builder()
                .appUserId(appUserId)
                .disposalId(disposalId).build());
    }

    public void updateDisposalAppInfo(Long disposalId, Long storeUserId, LocalDateTime now, String urn) {
        DisposalAppInfos disposalAppInfo = disposalAppInfosRepository.findByDisposalId(disposalId).orElseThrow(() ->
                new UpdateFailedException(ErrorDomain.DISPOSAL_APP_INFO)
        );
        disposalAppInfo.setCheckUserId(storeUserId);
        disposalAppInfo.setCheckAt(now);
        disposalAppInfo.setDisposalImg(urn);
    }
}
