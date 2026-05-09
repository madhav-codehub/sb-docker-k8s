package com.luv4code.sbdockerk8s.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class WishController {
    //http://localhost:8080/api/v1/greet?greet=Good Morning&name=Madhav
    @GetMapping("/greet")
    public ResponseEntity<String> greetWish(
            @RequestParam String greet,
            @RequestParam(required = false) String name) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Hi, " + name + ", " + greet + "!!");
    }
}
