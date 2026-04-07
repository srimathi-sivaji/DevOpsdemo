package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class OnlineOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineOrderApplication.class, args);
    }

    @PostMapping("/placeOrder")
    public String placeOrder(@RequestParam String itemName,
                             @RequestParam int quantity) {

        return "Order Confirmed! You ordered " + quantity + " " + itemName;
    }
}