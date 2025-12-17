package com.example.gateway.filter;

import com.example.gateway.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            try {
                String token = extractToken(exchange);

                if (StringUtils.hasText(token)) {
                    if (!jwtTokenProvider.validateToken(token)) {
                        log.warn("Token JWT invalide");
                        return onError(exchange, "Token JWT invalide", HttpStatus.UNAUTHORIZED);
                    }

                    String username = jwtTokenProvider.getUsernameFromToken(token);

                    exchange.getRequest().mutate()
                            .header("X-User-Id", username)
                            .build();

                    log.info("Token validé pour l'utilisateur: {}", username);
                }

            } catch (Exception ex) {
                log.error("Erreur lors de la validation du token JWT", ex);
                return onError(exchange, "Erreur lors de la validation du token", HttpStatus.UNAUTHORIZED);
            }

            return chain.filter(exchange);
        };
    }

    private String extractToken(ServerWebExchange exchange) {
        String bearerToken = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        exchange.getResponse().setStatusCode(httpStatus);
        return exchange.getResponse().setComplete();
    }

    public static class Config {}
}
