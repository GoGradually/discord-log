package me.gogradually.discordlog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @GetMapping("/error")
    public String throwError() {
        throw new MyException("This is a custom exception");
    }
}
