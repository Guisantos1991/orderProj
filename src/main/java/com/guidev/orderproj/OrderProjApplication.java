// `src/main/java/com/guidev/orderproj/OrderProjApplication.java`
package com.guidev.orderproj;

import com.guidev.orderproj.entities.Order;
import com.guidev.orderproj.services.OrderService;
import org.jspecify.annotations.NonNull;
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
    public void run(String @NonNull ... args) {
        int code = Integer.parseInt(System.console().readLine());
        double basic = Double.parseDouble(System.console().readLine());
        double discount = Double.parseDouble(System.console().readLine());


        Order order = new Order(code, basic, discount);

        double total = orderService.total(order);

        System.out.println("Pedido código " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", total);
    }
}