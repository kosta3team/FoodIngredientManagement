package kr.swdl.foodingredientmanagement.security;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.user.repository.UserRepository;
import kr.swdl.foodingredientmanagement.repository.entitiy.Users;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import java.io.IOException;


@Slf4j
public class JwtBasicAuthenticationFilter extends BasicAuthenticationFilter {

    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;

    public JwtBasicAuthenticationFilter(AuthenticationManager am, UserRepository userRepository, JwtTokenProvider jwtTokenProvider) {
        super(am);
        this.userRepository = userRepository;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/auth/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        String token = request.getHeader(JwtProperties.AT_HEADER_TITLE);
        if (null == token || !token.trim().startsWith(JwtProperties.PRE_TOKEN)) {
            chain.doFilter(request, response);
            return;
        }
        try {
            Long userId = jwtTokenProvider.getSubject(token);
            Users user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException(ErrorDomain.USER));
            AppUserDetails details = new AppUserDetails(user);
            Authentication auth = new UsernamePasswordAuthenticationToken(details, null, details.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(auth); // 연결
        } catch (TokenExpiredException e) {
            writeErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "TOKEN_EXPIRED");
            return;
        } catch (JWTVerificationException | NumberFormatException e) {
            writeErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "INVALID_TOKEN");
            return;
        } catch (NotFoundException e) {
            writeErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "NOT_FOUND");
            return;
        }
        chain.doFilter(request, response);
    }

    private void writeErrorResponse(
            HttpServletResponse response,
            int status,
            String message
    ) throws IOException {
        SecurityContextHolder.clearContext();
        response.setStatus(status);
        response.getWriter().write("{\"message\":\"" + message + "\"}");
        log.info(message);
    }
}