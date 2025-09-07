package com.example.cargo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargo")
@CrossOrigin(origins = "*")
public class CargoController {

    @Autowired
    private CargoRepository repository;

    @Autowired
    private CargoService service;

    @PostMapping("/calculate")
    public CargoOrder calculateOrder(@RequestBody CargoOrder input) {
        CargoOrder calculated = service.calculate(input);
        return repository.save(calculated);
    }

    @GetMapping("/orders")
    public List<CargoOrder> getAllOrders() {
        return repository.findAll();
    }
}
