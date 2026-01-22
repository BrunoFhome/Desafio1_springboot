package com.brunothome.desafio.services;

import org.springframework.stereotype.Service;

import com.brunothome.desafio.entities.Order;

@Service
public class ShippingService {
	
	
	public double shipment(Order order) {
		
		
		if(order.getBasic() < 100 ) {	
			return 20.00;
		}
		if(order.getBasic() > 100 && order.getBasic() < 200) {
			return 12.00;
		}
		else {
			return 0;
		}
		
	}
	

}

