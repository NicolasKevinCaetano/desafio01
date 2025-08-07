package com.devsuperior.desafio;

import com.devsuperior.entities.Order;
import com.devsuperior.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.devsuperior.desafio", "com.devsuperior.services"})
public class DesafioApplication implements CommandLineRunner {

    private final OrderService orderService;

    public DesafioApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DesafioApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Código do pedido: ");
        int code = sc.nextInt();

        System.out.print("Valor básico: ");
        double basic = sc.nextDouble();

        System.out.print("Desconto (%): ");
        double discount = sc.nextDouble();

        Order order = new Order(code, basic, discount);
        double total = orderService.total(order);

        System.out.printf("Pedido código %d%n", order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", total);

        sc.close();
    }
}