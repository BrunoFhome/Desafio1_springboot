package com.brunothome.desafio;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.brunothome.desafio.entities.Order;
import com.brunothome.desafio.services.OrderService;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner{

	@Autowired
	private OrderService orderService;
	
	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("digite o codigo");
		int cod = sc.nextInt();
		System.out.println("digite valor basico: ");
		double basic = sc.nextDouble();
		System.out.println("Digite porcentagem de desconto: ");
		double discount = sc.nextDouble();
		
		Order order1 = new Order(cod, basic, discount);

		
		System.out.println("Pedido codigo: " + order1.getCode());
		System.out.println("Valor total: R$" + (orderService.total(order1)));
		
		
		
		sc.close();
		
	}

}
