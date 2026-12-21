package kr.swdl.foodingredientmanagement.security;

import kr.swdl.foodingredientmanagement.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CorsFilter corsFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration ac) throws Exception { return ac.getAuthenticationManager();}



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager am, UserRepository userRepository, JwtTokenProvider jwtTokenProvider, AuthService authService, RefreshTokenCookieHandler refreshTokenCookieHandler) {

        http.csrf(csrf -> csrf.disable());

        // 자동 JSessionId 생성 막기 -> STATELESS
        http.sessionManagement(sessionManagementConfigurer -> sessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // corsFilter 등록 -> UI 서버 분리로 인해 도메인이 변경됨 -> 요청을 보낼수 있는 서버 설정
        http.addFilter(corsFilter);

        // JWT 정책에 따른 인증.인가 필터 등록
         http.addFilter(new JwtAuthenticationFilter(am, jwtTokenProvider, authService, refreshTokenCookieHandler)); // 토큰 생성 및 브라우저에 토큰 부여
         http.addFilter(new JwtBasicAuthenticationFilter(am, userRepository, jwtTokenProvider)); // 토큰 검증

        http.authorizeHttpRequests(auth ->
                auth.requestMatchers(
                                "/loginView",
                                "/css/**",
                                "/js/**",
                                "/auth/**",
                                // swagger
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers("/join").hasRole("HQ_ADMIN")
                        .requestMatchers("/hq/admin/**").hasRole("HQ_ADMIN")
                        .requestMatchers("/hq/**", "/api/*/hq/**").hasAnyRole("HQ")
                        .requestMatchers("/store/**", "/api/*/store/**").hasAnyRole("STORE")
                        .anyRequest().authenticated()
        );

        return http.build();
    }
}
