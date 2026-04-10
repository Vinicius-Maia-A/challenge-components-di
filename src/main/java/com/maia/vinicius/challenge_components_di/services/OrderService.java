package com.maia.vinicius.challenge_components_di.services;

import org.springframework.stereotype.Service;

import com.maia.vinicius.challenge_components_di.entitites.Order;

@Service
public class OrderService {

    private ShippingService shippingService;

    public OrderService(ShippingService s) {
        this.shippingService = s;
    }

    public double total(Order order) {
        double shipment = shippingService.shipment(order);
        double discount = order.getBasic() * (order.getDiscount()/100);
        return shipment + order.getBasic() - discount;
    }
    
}
