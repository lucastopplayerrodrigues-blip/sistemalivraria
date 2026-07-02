package SistemaLivraria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"livraria"})
@EnableJpaRepositories(basePackages = {"livraria"})
@EntityScan(basePackages = {"livraria"})
public class SistemaLivrariaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaLivrariaApplication.class, args);
    }
}
