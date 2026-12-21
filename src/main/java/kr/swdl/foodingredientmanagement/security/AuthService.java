package kr.swdl.foodingredientmanagement.security;


import com.auth0.jwt.exceptions.JWTVerificationException;
import kr.swdl.foodingredientmanagement.security.dto.UpdatedTokenDTO;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.InvalidRefreshTokenException;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.user.repository.UserRepository;
import kr.swdl.foodingredientmanagement.user.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;

    @Transactional(noRollbackFor = InvalidRefreshTokenException.class)
    public UpdatedTokenDTO reissue(String refreshToken) {
        Long userId = null;
        try {
            userId = jwtTokenProvider.verifyRT(refreshToken);
        } catch (JWTVerificationException | NumberFormatException e) {
            throw new InvalidRefreshTokenException(ErrorDomain.REFRESHTOKEN);
        }

        RefreshToken rt = refreshTokenRepository.findById(userId).orElseThrow(() -> new NotFoundException(ErrorDomain.REFRESHTOKEN));
        if (false == rt.getRefreshToken().equals(refreshToken)) { // 잘못된 토큰
            refreshTokenRepository.delete(rt);
            throw new InvalidRefreshTokenException(ErrorDomain.REFRESHTOKEN);
        }

        Users user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException(ErrorDomain.USER));
        String updatedRT = jwtTokenProvider.createRefreshToken(userId);
        rt.updateRefreshToken(updatedRT);

        return UpdatedTokenDTO.builder()
                .accessToken(jwtTokenProvider.createAccessToken(userId, user.getUserName(), user.getStoreId(), user.getRole()))
                .refreshToken(updatedRT).build();
    }

    @Transactional
    public String updateRefreshToken(Long userId) {
        String rt = jwtTokenProvider.createRefreshToken(userId);
        Optional<RefreshToken> optionalRefreshToken = refreshTokenRepository.findById(userId);
        if (optionalRefreshToken.isPresent()) {
            optionalRefreshToken.get().updateRefreshToken(rt);
        } else {
            refreshTokenRepository.save(RefreshToken.builder().userId(userId).refreshToken(rt).build());
        }
        return rt;
    }

    public void logout(String refreshToken) {
        if (null == refreshToken)
            return;
        Long userId = null;
        try {
            userId = jwtTokenProvider.verifyRT(refreshToken);
        } catch (JWTVerificationException | NumberFormatException e) {
            return;
        }
        refreshTokenRepository.deleteById(userId);
    }
}
