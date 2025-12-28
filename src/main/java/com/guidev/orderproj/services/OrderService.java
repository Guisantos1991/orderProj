// `src/main/java/com/guidev/orderproj/services/OrderService.java`
package com.guidev.orderproj.services;

import com.guidev.orderproj.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ShipmentService shipmentService;

    public OrderService(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    public double total(Order order) {
        double discountValue = order.getBasic() * order.getDiscount() / 100.0;
        double discountedPrice = order.getBasic() - discountValue;
        double freight = shipmentService.shipment(order);

        return discountedPrice + freight;
    }
}