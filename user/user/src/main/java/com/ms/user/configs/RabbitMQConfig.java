package com.ms.user.configs;

//import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        //ObjectMapper objectMapper = new ObjectMapper();
        return new JacksonJsonMessageConverter();
    }
}

