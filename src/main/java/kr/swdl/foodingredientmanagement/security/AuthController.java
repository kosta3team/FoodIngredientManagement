package kr.swdl.foodingredientmanagement.security;

import kr.swdl.foodingredientmanagement.security.dto.UpdatedTokenDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenCookieHandler refreshTokenCookieHandler;

    @PostMapping("/reissue")
    public ResponseEntity<?> reissue(@CookieValue(name = JwtProperties.RT_HEADER_TITLE, required = false) String refreshToken) {

        UpdatedTokenDTO tokens = authService.reissue(refreshToken);

        return ResponseEntity.ok()
                .header(JwtProperties.AT_HEADER_TITLE, JwtProperties.PRE_TOKEN + tokens.getAccessToken())
                .header(HttpHeaders.SET_COOKIE, refreshTokenCookieHandler.createResponseCookie(tokens.getRefreshToken())).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@CookieValue(name = JwtProperties.RT_HEADER_TITLE, required = false)String refreshToken) {
        authService.logout(refreshToken);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshTokenCookieHandler.deleteResponseCookie()).build();
    }
}
