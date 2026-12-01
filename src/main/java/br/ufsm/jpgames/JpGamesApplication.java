package br.ufsm.jpgames;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@OpenAPIDefinition(
        info = @Info(
                title = "API JpGames",
                version = "1.0",
                description = "API REST da loja de jogos digitais JpGames - POO Web II"
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
@SpringBootApplication
@ComponentScan(basePackages = {
        "controller",
        "service",
        "repository",
        "exception",
        "security"
})
@EntityScan(basePackages = {
        "model"
})
@EnableJpaRepositories(basePackages = {
        "repository"
})
public class JpGamesApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpGamesApplication.class, args);
    }
}