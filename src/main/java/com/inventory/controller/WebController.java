package com.inventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    // Serves the main frontend HTML page at http://localhost:8080
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
