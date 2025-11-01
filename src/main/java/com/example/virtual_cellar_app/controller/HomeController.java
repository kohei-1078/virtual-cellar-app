package com.example.virtual_cellar_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String dashboard() {
        return "dashboard"; // メニュー付きトップ
    }
}
