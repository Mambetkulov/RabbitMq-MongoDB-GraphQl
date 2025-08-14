package yohiplatform.usergraph;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class UserGraphApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserGraphApplication.class, args);
    }

}
