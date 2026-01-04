package com.example.demo.controllers;

import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;



    @GetMapping("/profile")
    public String profile(Authentication auth, Model model){
        userService.findByUsername(auth.getName())
                .ifPresent(user -> model.addAttribute("user", user));
        return "profile";
    }
}