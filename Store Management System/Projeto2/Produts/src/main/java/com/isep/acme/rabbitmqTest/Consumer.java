package com.isep.acme.rabbitmqTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.isep.acme.model.User;
import com.isep.acme.services.UserService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
public class Consumer {
    @Autowired
    private UserService userService;

    @RabbitListener(queues = {"queue_test"})
    public void consume(String message,@Header("sender") String sender){
        if(sender.equals("user")){
            System.out.println("A mensagem recebida na queue 2 -> \n"+ message);
            try {
                userService.save(message);
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
