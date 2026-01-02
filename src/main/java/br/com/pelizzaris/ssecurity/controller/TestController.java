package br.com.pelizzaris.ssecurity.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/test")
public class TestController {

    @GetMapping("/admin")
    @ResponseStatus(HttpStatus.OK)
    public String testAdmin(){
        return "Admin";
    }

    @GetMapping(value = "/user")
    @ResponseStatus(HttpStatus.OK)
    public String testUser(){
        return "User";
    }
}
