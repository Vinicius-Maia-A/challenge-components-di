package com.maia.vinicius.challenge_components_di.services;

import org.springframework.stereotype.Service;

import com.maia.vinicius.challenge_components_di.entitites.Order;

@Service
public class ShippingService {

    public Double shipment(Order order) {
        double basic = order.getBasic();

        if(basic < 100) return 20.0;
        else if(basic >= 100 && basic < 200) return 12.0;
        return 0.0;
    }
}
