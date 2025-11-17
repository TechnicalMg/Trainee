package com.restcontroller.creatingAPIs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/", "/{path:[^\\.]*}"})
    public String home() {
        return "forward:/index.html"; // Forward all non-static, non-API requests to index.html
    }
}