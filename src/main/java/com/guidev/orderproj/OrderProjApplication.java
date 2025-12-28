// `src/main/java/com/guidev/orderproj/OrderProjApplication.java`
package com.guidev.orderproj;

import com.guidev.orderproj.entities.Order;
import com.guidev.orderproj.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderProjApplication implements CommandLineRunner {

    private final OrderService orderService;

    public OrderProjApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(OrderProjApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Order order = new Order(1034, 150.0, 20.0);

        double total = orderService.total(order);

        System.out.println("Pedido código " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", total);
    }
}