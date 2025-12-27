package com.example.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class YtController {

    @GetMapping("/")
    public String getHome() {
        return "index";
    }

}
