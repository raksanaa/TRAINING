package com.example.Springsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.net.ssl.HandshakeCompletedEvent;

@RestController
public class HelloController {


    @GetMapping("/home")
    public String hello(){
        return"Welcome to Ai";
    }
    @GetMapping("/csrf-token")
    public String home(HttpServletRequest request){
        return "SpringBoot Cource"+request.getAttribute("_csrf");
    }
    @PostMapping("about")
    public String about(){
        return "hi guys";
    }

    
}
