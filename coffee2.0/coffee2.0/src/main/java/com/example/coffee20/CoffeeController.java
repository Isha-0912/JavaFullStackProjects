package com.example.coffee20;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/coffee")
public class CoffeeController {
    private final coffeeService service;
    public CoffeeController (coffeeService service){
        this.service=service;
    }
    @PostMapping
    public CoffeeOrder orderCoffee(@RequestBody  CoffeeOrder order){
        return service.orderCoffee(order);
    }
    @GetMapping
    public List<CoffeeOrder> getOrder(){
        return service.getOrder();
    }
}
