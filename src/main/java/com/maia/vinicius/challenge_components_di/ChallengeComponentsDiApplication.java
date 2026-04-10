package com.maia.vinicius.challenge_components_di;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.maia.vinicius.challenge_components_di.entitites.Order;
import com.maia.vinicius.challenge_components_di.services.OrderService;

@SpringBootApplication
public class ChallengeComponentsDiApplication implements CommandLineRunner {


	private OrderService orderService;

	public ChallengeComponentsDiApplication(OrderService orderService) {
		this.orderService = orderService;
	}
	public static void main(String[] args) {
		SpringApplication.run(ChallengeComponentsDiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order1 =  new Order(1, 150.0, 20.0);
		
		double o1Totalvalue = orderService.total(order1);
		
		System.out.printf("Pedido do código %d\nValor total: R$ %.2f", order1.getCode(), o1Totalvalue);
	}

}
