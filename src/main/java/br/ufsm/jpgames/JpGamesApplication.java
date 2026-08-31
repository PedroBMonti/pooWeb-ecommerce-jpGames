package br.ufsm.jpgames;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "controller",
        "service",
        "repository"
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