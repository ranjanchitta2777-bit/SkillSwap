package com.skillswap.skillswap.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to SkillSwap! Learn Something. Teach Something. Exchange Skills.";
    }
    @GetMapping("/about")
public String about() {
    return "SkillSwap is a platform where people exchange skills without money.";
}
}
