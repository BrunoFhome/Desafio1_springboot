package com.brunothome.desafio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.brunothome.desafio.entities.Order;

@Service
public class OrderService {
	
	@Autowired
	private ShippingService shippingService;
	
	
	
	public double total(Order order) {
		double valorDescontado = (order.getBasic() * order.getDiscount()) / 100 ;
		double valorTotal = order.getBasic() - valorDescontado;
		
		return valorTotal + shippingService.shipment(order);
		
	}
	

}
