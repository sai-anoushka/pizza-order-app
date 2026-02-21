package com.codewithanoush.pizzaorderapp.service;

import com.codewithanoush.pizzaorderapp.entity.Order;
import com.codewithanoush.pizzaorderapp.entity.Pizza;
import com.codewithanoush.pizzaorderapp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PizzaService pizzaService;

    public Order placeOrder(Long pizzaId, int quantity, String customerName, String address) {
        Pizza pizza = pizzaService.getPizzaById(pizzaId);
        Order order = new Order();
        order.setPizza(pizza);
        order.setQuantity(quantity);
        order.setCustomerName(customerName);
        order.setAddress(address);
        order.setTotalPrice(pizza.getPrice() * quantity);
        return orderRepository.save(order);
    }
}