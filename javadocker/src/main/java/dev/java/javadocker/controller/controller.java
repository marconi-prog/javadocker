package dev.java.javadocker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class controller {

    @GetMapping("/docker")
    public String mensagem(){
        return "essa e uma aplicacao docker";
    }
}
