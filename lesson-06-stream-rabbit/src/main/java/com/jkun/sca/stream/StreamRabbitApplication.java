package com.jkun.sca.stream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Consumer;

@SpringBootApplication
public class StreamRabbitApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamRabbitApplication.class, args);
    }

    @Bean
    public Consumer<String> demoConsumer() {
        return payload -> System.out.println("[stream-demo] consume message: " + payload);
    }
}
