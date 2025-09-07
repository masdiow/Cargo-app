package com.example.cargo;

import org.springframework.stereotype.Service;

@Service
public class CargoService {
    public CargoOrder calculate(CargoOrder order) {
        double volume = order.getLength() * order.getWidth() * order.getHeight();
        String truck = "CDE";
        if (volume > 8 || order.getWeight() > 2000) truck = "CDD";
        if (volume > 15 || order.getWeight() > 4000) truck = "Fuso";
        if (volume > 30 || order.getWeight() > 8000) truck = "Tronton";
        long price = 3000L * 500;

        order.setVolume(volume);
        order.setTruckType(truck);
        order.setPrice(price);
        return order;
    }
}
