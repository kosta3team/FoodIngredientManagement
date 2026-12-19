package kr.swdl.foodingredientmanagement.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.disposalstatics.repository.StoreRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.UUID;

@Component
@Slf4j
public class JwtTokenProvider {
    private final StoreRepository storeRepository;
    private final JWTVerifier accessTokenVerifier;
    private final JWTVerifier refreshTokenVerifier;
    private final Algorithm accessTokenAlgorithm;
    private final Algorithm refreshTokenAlgorithm;

    public JwtTokenProvider(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
        accessTokenAlgorithm = Algorithm.HMAC512(JwtProperties.AT_SECRET_KEY);
        accessTokenVerifier = JWT.require(accessTokenAlgorithm).withClaim("type", "access").build();

        refreshTokenAlgorithm = Algorithm.HMAC256(JwtProperties.RT_SECRET_KEY);
        refreshTokenVerifier = JWT.require(refreshTokenAlgorithm).withClaim("type", "refresh").build();

    }

    public String createAccessToken(Long userId, String userName, Long storeId, String role) {

        String storeName = (null == storeId) ?
                "" : storeRepository.findById(storeId).orElseThrow(
                        () -> new NotFoundException(ErrorDomain.STORE)).getStoreName();

        return JWT.create() // 우리프로젝트는 권한을 받아가는게 제일 바람직하다.
                .withSubject(userId.toString())
                .withExpiresAt(new Date(System.currentTimeMillis() + JwtProperties.AT_EX_TIME))
                .withClaim("userName", userName)
                .withClaim("storeName", storeName)
                .withClaim("role", role)
                .withClaim("type", "access")
                .sign(accessTokenAlgorithm);
    }

    public String createRefreshToken(Long userId) {
        return JWT.create()
                .withSubject(userId.toString())
                .withExpiresAt(new Date(System.currentTimeMillis() + JwtProperties.RT_EX_TIME))
                .withClaim("type", "refresh")
                .withJWTId(UUID.randomUUID().toString())
                .sign(refreshTokenAlgorithm);
    }

    public Long getClaimAsLong(String token, String claimName) {
        return verifyAT(token).getClaim(claimName).asLong();
    }

    public String getClaimAsString(String token, String claimName) {
        return verifyAT(token).getClaim(claimName).asString();
    }

    public Long getSubject(String token) {
        return Long.valueOf(verifyAT(token).getSubject());
    }

    public Long verifyRT(String refreshToken) {
        return Long.valueOf(refreshTokenVerifier.verify(refreshToken).getSubject());
    }

    private String parseTokenPrefix(String accessToken) {
        return accessToken.trim().replace(JwtProperties.PRE_TOKEN, "");
    }

    private DecodedJWT verifyAT(String jwtHeader) {
        return accessTokenVerifier.verify(parseTokenPrefix(jwtHeader));
    }
}
