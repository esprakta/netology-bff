package ru.netology.site_bff_service.service;

import ru.netology.site_bff_service.model.User;
import ru.netology.site_bff_service.model.Order;
import ru.netology.site_bff_service.model.UserProfile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class BffService {

    private final RestTemplate restTemplate;

    @Value("${user-service.url}")
    private String userServiceUrl;

    @Value("${order-service.url}")
    private String orderServiceUrl;

    public BffService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public UserProfile getUserProfile(Long userId) {
        User user = restTemplate.getForObject(
                userServiceUrl + "/api/users/{userId}",
                User.class,
                userId
        );

        if (user == null) {
            return null;
        }

        Order[] ordersArray = restTemplate.getForObject(
                orderServiceUrl + "/api/orders/by-user/{userId}",
                Order[].class,
                userId
        );

        List<Order> orders = ordersArray != null ?
                Arrays.asList(ordersArray) :
                Collections.emptyList();

        return new UserProfile(user, orders);
    }
}