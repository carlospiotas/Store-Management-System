package com.isep.acme.rabbitmqTest;


import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Producer {
    private RabbitTemplate rabbitTemplate;
    //private FanoutExchange fanoutExchange;


    public Producer(RabbitTemplate rabbitTemplate,FanoutExchange fanoutExchange) {
        this.rabbitTemplate = rabbitTemplate;
        //this.fanoutExchange = fanoutExchange;
    }

    public void sendMessage(String message){
        MessageProperties properties = new MessageProperties();
        properties.setHeader("sender", "product_create");

        Message messageTest = new Message(message.getBytes(), properties);

        rabbitTemplate.convertAndSend("exchange_test","", messageTest);
    }
}
