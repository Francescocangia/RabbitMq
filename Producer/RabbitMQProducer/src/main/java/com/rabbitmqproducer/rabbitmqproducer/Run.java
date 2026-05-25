package com.rabbitmqproducer.rabbitmqproducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;



    @Component
    public class Run implements CommandLineRunner {

        @Autowired
        private Producer producer;

        @Override
        public void run(String... args) {
            producer.inviaMessaggio();
        }
    }


