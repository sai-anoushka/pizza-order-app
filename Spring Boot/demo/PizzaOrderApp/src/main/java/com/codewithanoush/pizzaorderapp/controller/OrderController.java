package com.codewithanoush.pizzaorderapp.controller;

import com.codewithanoush.pizzaorderapp.entity.Order;
import com.codewithanoush.pizzaorderapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public Order placeOrder(@RequestParam Long pizzaId,
                            @RequestParam int quantity,
                            @RequestParam String customerName,
                            @RequestParam String address) {
        return orderService.placeOrder(pizzaId, quantity, customerName, address);
    }
}