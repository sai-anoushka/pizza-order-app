package com.codewithanoush.pizzaorderapp.repository;

import com.codewithanoush.pizzaorderapp.entity.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
}