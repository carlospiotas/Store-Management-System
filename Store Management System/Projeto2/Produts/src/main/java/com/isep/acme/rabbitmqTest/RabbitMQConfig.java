package com.isep.acme.rabbitmqTest;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Bean
    public Queue queue(){
        return new Queue("queue_test");
    }
    @Bean
    public FanoutExchange exchange(){
        return new FanoutExchange("exchange_test");
    }

    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue())
                .to(exchange());
    }

}
