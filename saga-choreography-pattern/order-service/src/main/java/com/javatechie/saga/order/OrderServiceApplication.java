package com.javatechie.saga.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.javatechie.saga.order")
public class OrderServiceApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(OrderServiceApplication.class);
    }
}