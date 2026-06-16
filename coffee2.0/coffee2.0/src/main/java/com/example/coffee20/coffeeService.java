package com.example.coffee20;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class coffeeService {
    private List<CoffeeOrder> orders = new ArrayList<>();
    public int idcounter=1;

    public CoffeeOrder orderCoffee(CoffeeOrder partialOrder){
        partialOrder.setId(idcounter++);
        orders.add(partialOrder);
        return partialOrder;
    }
    public List<CoffeeOrder> getOrder(){
        return orders;
    }
}
