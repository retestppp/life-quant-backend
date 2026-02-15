package com.example.exercise.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
//@RequiredArgsConstructor
public class HomeController {


    @GetMapping("/")
    public String index() {
        log.info("index");
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        log.info("login");
        return "loginPage";
    }
}