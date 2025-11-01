package com.example.springmodels.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        @RequestParam(value = "logout", required = false) String logout,
                        @RequestParam(value = "expired", required = false) String expired,
                        @RequestParam(value = "timeout", required = false) String timeout,
                        @RequestParam(value = "invalid", required = false) String invalid,
                        @RequestParam(value = "registered", required = false) String registered,
                        Model model) {
        return "login";
    }
}
