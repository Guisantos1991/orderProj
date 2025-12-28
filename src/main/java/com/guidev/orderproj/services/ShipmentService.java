// `src/main/java/com/guidev/orderproj/services/ShipmentService.java`
package com.guidev.orderproj.services;

import com.guidev.orderproj.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShipmentService {

    public double shipment(Order order) {

        if (order.getBasic() < 100.0) {
            return 20.0;
        } else if (order.getBasic() <= 200.0) {
            return 12.0;
        } else {
            return 0.0;
        }
    }
}