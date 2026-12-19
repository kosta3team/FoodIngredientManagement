package kr.swdl.foodingredientmanagement.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import kr.swdl.foodingredientmanagement.security.util.AuthUser;
import org.springdoc.core.utils.SpringDocUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.CookieValue;

@Configuration
public class SwaggerConfig {

    static {
        // swagger ui 에서 보여지지 않아도 되는 클래스 무시하기 (주로 자동 주입되는 경우)
        SpringDocUtils.getConfig().addAnnotationsToIgnore(AuthUser.class, CookieValue.class);
    }

    @Bean
    public OpenAPI openAPI() {
        String jwtSchemeName = "Bearer Authentication";
        SecurityRequirement securityRequirement =
                new SecurityRequirement()
                        .addList(jwtSchemeName);
        Components components = new Components()
                .addSecuritySchemes(
                        jwtSchemeName,
                        new SecurityScheme()
                                .name(jwtSchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                );
        return new OpenAPI()
                .components(components)
                .addSecurityItem(securityRequirement);
    }
}
