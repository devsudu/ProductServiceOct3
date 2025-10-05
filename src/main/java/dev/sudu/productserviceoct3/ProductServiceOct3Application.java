package dev.sudu.productserviceoct3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ProductServiceOct3Application {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceOct3Application.class, args);
    }

}
