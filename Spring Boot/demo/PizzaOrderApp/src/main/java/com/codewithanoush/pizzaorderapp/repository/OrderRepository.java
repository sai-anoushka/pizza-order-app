package com.codewithanoush.pizzaorderapp.repository;

import com.codewithanoush.pizzaorderapp.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}