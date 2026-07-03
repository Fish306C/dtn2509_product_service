package org.example.dtn2509productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@EnableJpaAuditing
@SpringBootApplication
public class Dtn2509ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(Dtn2509ProductServiceApplication.class, args);
    }

}
