package ru.netology.user_service.service;

import ru.netology.user_service.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final Map<Long, User> users = new HashMap<>();

    public UserService() {
        users.put(1L, new User(
                1L,
                "Иванов Иван Иванович",
                "г. Москва, ул. Ленина 1",
                "+7 999 111 1111",
                "ivanov@example.com"
        ));

        users.put(2L, new User(
                2L,
                "Петрова Мария Сергеевна",
                "г. Санкт-Петербург, Невский пр. 20",
                "+7 999 222 2222",
                "petrova@example.com"
        ));
    }

    public User getUserById(Long userId) {
        return users.get(userId);
    }
}