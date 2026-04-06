package com.alpha.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/api/security/v1/home")
    public String getHome() {
        return "Home";
    }

    @GetMapping("/api/security/v1/house")
    public String getHouse() {
        return "House";
    }

    @GetMapping("/api/security/v1/villa")
    public String getVilla() {
        return "Villa";
    }
}
