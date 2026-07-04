package com.i2iacademi.i2i_academy_springbootcamp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String welcome() {
        return "Welcome to i2i Academy";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World from i2i Academy!";
    }
}
