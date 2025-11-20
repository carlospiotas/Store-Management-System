package com.isep.acme.RabbitMQ;


import com.isep.acme.services.ProductService;
import com.isep.acme.services.ProductServiceImpl;
import com.isep.acme.services.UserService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewConsumer {

    @Autowired
    private UserService userService;
    @Autowired
    private ProductServiceImpl productService;

    @RabbitListener(queues = {"queue_test"})
    public void consume(String message,@Header("sender") String sender){
        if(sender.equals("user_create")){
            System.out.println("User CREATE message: \n"+ message);
            userService.save(message);
        }
        else if(sender.equals("product_create"))
        {
            System.out.println("Product CREATE message: \n"+ message);
            productService.create(message);
        }
        else if(sender.equals("user_patch"))
        {
            System.out.println("User UPDATE message: \n"+ message);

        }
        else if(sender.equals("product_delete"))
        {
            System.out.println("Product DELETE message: \n"+ message); //Tem de receber apenas o sku
            productService.deleteBySku(message);
        }
        else if(sender.equals("product_patch"))
        {
            System.out.println("Product UPDATE message: \n"+ message); //Update product

        }
    }
}
