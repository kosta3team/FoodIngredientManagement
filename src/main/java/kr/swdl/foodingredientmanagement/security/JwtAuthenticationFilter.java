package kr.swdl.foodingredientmanagement.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.swdl.foodingredientmanagement.controller.request.LoginRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends  UsernamePasswordAuthenticationFilter {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthService authService;
    private final RefreshTokenCookieHandler refreshTokenCookieHandler;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        try {
            LoginRequestDTO loginRequestDTO = new ObjectMapper().readValue(request.getInputStream(), LoginRequestDTO.class);
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword());
            Authentication auth = authenticationManager.authenticate(authenticationToken);
            return auth;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
        AppUserDetails userDetail  = (AppUserDetails)authResult.getPrincipal();
        String accessToken = jwtTokenProvider.createAccessToken(userDetail.getUserId(), userDetail.getUserName(), userDetail.getStoreId(), userDetail.getUserRole());
        String refreshToken = authService.updateRefreshToken(userDetail.getUserId());

        response.addHeader(JwtProperties.AT_HEADER_TITLE, JwtProperties.PRE_TOKEN + accessToken); // 헤더에 JWT 묻히기
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookieHandler.createResponseCookie(refreshToken));
        response.getWriter().println(new ObjectMapper().writeValueAsString(Map.of("message", "loginOK"))); // 로그인 성공시 메세지 반환
    }
}
