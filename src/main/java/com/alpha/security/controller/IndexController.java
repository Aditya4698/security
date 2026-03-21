package com.alpha.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {

    @GetMapping("/api/security/v1/index")
    public String getHome() {
        return "Index";
    }
}
