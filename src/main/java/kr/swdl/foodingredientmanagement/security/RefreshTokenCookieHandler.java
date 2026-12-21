package kr.swdl.foodingredientmanagement.security;

import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class RefreshTokenCookieHandler {

    /**
     * HTTP/1.1 200 OK
     * Set-Cookie: refreshToken=eyJhbGciOiJIUzI1NiJ9...; Path=/reissue; Max-Age=604800; Secure; HttpOnly; SameSite=Strict
     */
    public String createResponseCookie(String refreshToken) {
        return ResponseCookie.from(JwtProperties.RT_HEADER_TITLE, refreshToken)
                .httpOnly(true)                                   // JS에서 읽을 수 없음 -> XSS 공격으로 악성 JavaScript가 실행되더라도 Refresh Token을 직접 탈취하기 어렵게 만들기 위해
                .secure(true)                                     // HTTPS에서만 전송 -> Refresh Token은 새로운 Access Token을 발급받을 수 있는 중요한 인증 정보이므로 암호화된 통신에서만 전달하도록 제한
                .sameSite("Strict")                               // 다른 사이트에서 보낸 요청에는 쿠키를 싣지 않음
                .path("/auth")                                 // 이 경로로 가는 요청에만 쿠키가 전송됨
                .maxAge(Duration.ofMillis(JwtProperties.RT_EX_TIME)) // 토큰 만료 시간과 맞춤
                .build().toString();

    }

    /**
     * 로그아웃용 쿠키 삭제
     * 발급 시와 이름, path, 속성이 같아야 브라우저가 같은 쿠키로 인식하고 삭제한다.
     */
    public String deleteResponseCookie() {
        return ResponseCookie.from(JwtProperties.RT_HEADER_TITLE, "")
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .path("/auth")
                .maxAge(0)                                        // 즉시 만료 -> 브라우저에서 삭제
                .build().toString();
    }
}
