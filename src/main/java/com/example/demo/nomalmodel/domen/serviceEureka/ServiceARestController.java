package com.example.demo.nomalmodel.domen.serviceEureka;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceARestController {
    @GetMapping("/helloWorld")
    public String testHelloWorld(){
        return "Hello World";
    }
}
