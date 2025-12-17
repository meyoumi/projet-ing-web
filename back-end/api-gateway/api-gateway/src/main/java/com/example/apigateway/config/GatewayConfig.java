package com.example.gateway.config;

import com.example.gateway.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Le reste du code de la classe GatewayConfig suit ici...

@Configuration
@RequiredArgsConstructor
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
// ...
                // Route pour Auth-Service
                .route("auth-service", r -> r
                        .path("/auth/**")
                        .filters(f -> f.rewritePath("/auth(?<remaining>.*)", "/api/auth${remaining}")) // MODIFICATION ICI
                        .uri("http://localhost:8081" )
                )

                // Route pour Event-Service
                .route("event-service", r -> r
                        .path("/events/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .rewritePath("/events(?<remaining>.*)", "/api/events${remaining}")) // MODIFICATION ICI
                        .uri("http://localhost:8082" )
                )

                // Route pour Participant-Service
                .route("participant-service", r -> r
                        .path("/participants/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .rewritePath("/participants(?<remaining>.*)", "/api/participants${remaining}")) // MODIFICATION ICI
                        .uri("http://localhost:8083" )
                )

                // Route pour Notification-Service
                .route("notification-service", r -> r
                        .path("/notifications/**")
                        .filters(f -> f.filter(jwtAuthenticationFilter.apply(new JwtAuthenticationFilter.Config()))
                                .rewritePath("/notifications(?<remaining>.*)", "/api/notifications${remaining}")) // MODIFICATION ICI
                        .uri("http://localhost:8084" )
                )
// ...


                .build();
    }

}
