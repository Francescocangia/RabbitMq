package com.rabbitmqproducer.rabbitmqproducer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Producer {



        @Autowired
        private RabbitTemplate rabbitTemplate;

        public void inviaMessaggio() {
            String messaggio = "Ciao da Spring Boot!";
            rabbitTemplate.convertAndSend("myExchange", "myRoutingKey", messaggio);
            System.out.println("Inviato: " + messaggio);
        }
    }

