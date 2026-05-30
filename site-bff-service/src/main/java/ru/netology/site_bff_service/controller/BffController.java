package ru.netology.site_bff_service.controller;

import ru.netology.site_bff_service.model.UserProfile;
import ru.netology.site_bff_service.service.BffService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final BffService bffService;

    public BffController(BffService bffService) {
        this.bffService = bffService;
    }

    @GetMapping("/user/{userId}")
    public UserProfile getUserProfile(@PathVariable Long userId) {
        return bffService.getUserProfile(userId);
    }
}