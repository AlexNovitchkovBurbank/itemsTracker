package com.example.springbootdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping(path = "/items")
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDemoApplication.class, args);
    }

    @GetMapping ("/get/id")
    public ResponseEntity<Item> getItemById(@RequestParam(value = "id", defaultValue = "0") String id) {
        if (id.equals("2")) {
            Item item = new Item("SC100");
            return ResponseEntity.ok(item);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping(path= "/add")
    public ResponseEntity<String> addItem(@RequestBody Item item) {
        return ResponseEntity.ok("success");
    }
}
