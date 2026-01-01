package me.gogradually.discordlog.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class MyControllerAdvice {
    @ExceptionHandler(MyException.class)
    public String handleMyException(MyException ex) {
        log.error(ex.getMessage(), ex);
        return "Error: " + ex.getMessage();
    }
}
