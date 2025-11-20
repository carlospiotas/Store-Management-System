package com.isep.acme.RabbitMQ;


import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewProducer {
    private RabbitTemplate rabbitTemplate;

    public ReviewProducer(RabbitTemplate rabbitTemplate, FanoutExchange fanoutExchange) {
        this.rabbitTemplate = rabbitTemplate;

    }

    public void sendMessage(String message, String header){
        MessageProperties properties = new MessageProperties();
        properties.setHeader("sender", header);

        Message messageTest = new Message(message.getBytes(), properties);

        rabbitTemplate.convertAndSend("exchange_test","", messageTest);
    }
}
