package com.rabbitmqconsumer.rabbitmqconsumer;

import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer {
    //NOTA. USANDO @RRABBITLISTENER IL CONSUMER SI SCRIVE COSI E NEL PRODUCER NON HO BISOGNO DI FARE LA CLASSE CONFIG CON I BEAN DI BINDING ETC.
    //Ma se voglio personalizzare deo usare laclasse config con i bean di binding etc sull'app producer e il consumer si scrive in modo diverso.

        @RabbitListener(bindings = @QueueBinding(
                value = @Queue(value = "myQueue", durable = "true"),
                exchange = @Exchange(value = "myExchange", type = ExchangeTypes.DIRECT),
                key = "myRoutingKey"
        ))
        public static void ricevi(String messaggio) {
            System.out.println("Ricevuto: " + messaggio);
        }
    }
