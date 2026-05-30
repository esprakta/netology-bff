package ru.netology.order_service.service;

import ru.netology.order_service.model.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final List<Order> orders = List.of(
            new Order(101L, 1L, new BigDecimal("1500.00"), "RUB",
                    Arrays.asList("Ноутбук", "Мышь")),
            new Order(102L, 1L, new BigDecimal("300.50"), "RUB",
                    Arrays.asList("Клавиатура")),
            new Order(103L, 2L, new BigDecimal("25000.00"), "RUB",
                    Arrays.asList("Телевизор", "Кабель HDMI"))
    );

    public List<Order> getOrdersByUserId(Long userId) {
        return orders.stream()
                .filter(order -> order.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
}