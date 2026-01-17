package com.example.kafkaflink;

import com.example.kafkaflink.producer.MessageProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KafkaFlinkApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaFlinkApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(MessageProducer producer) {
        return args -> {
            for (int i = 1; i <= 10; i++) {
                String message = "Hello World #" + i;
                producer.sendMessage(message);
                Thread.sleep(1000);
            }
        };
    }
}
