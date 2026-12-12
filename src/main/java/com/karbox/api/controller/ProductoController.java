package com.karbox.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProductoController {

    @GetMapping("/hola")
    public String hola() {
        return "Karbox funcionando";
    }
}