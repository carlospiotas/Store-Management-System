package com.isep.acme.RabbitMQ;

import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.*;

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
