package pe.nom.charlygastelo.app.yankiservice.infrastructure.config.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final SecurityPermitPathsProperties securityPermitPathsProperties;
    private final JwtValidationFilter jwtValidationFilter;

    @Bean
    public SecurityWebFilterChain filterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .authorizeExchange(ex -> {
                    if (!securityPermitPathsProperties.getPermitPaths().isEmpty()) {
                        ex.pathMatchers(securityPermitPathsProperties.getPermitPaths().toArray(String[]::new))
                                .permitAll();
                    }
                    ex.anyExchange().authenticated();
                })
                .addFilterAt(jwtValidationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}
