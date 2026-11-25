package br.ufsm.jpgames;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@OpenAPIDefinition(
        info = @Info(
                title = "API JpGames",
                version = "1.0",
                description = "API REST da loja de jogos digitais JpGames - POO Web II"
        )
)
@SpringBootApplication
@ComponentScan(basePackages = {
        "controller",
        "service",
        "repository",
        "exception"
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
