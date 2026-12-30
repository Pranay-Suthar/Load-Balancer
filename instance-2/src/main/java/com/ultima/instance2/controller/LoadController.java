package com.ultima.instance2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/load")
public class LoadController {

    @GetMapping("/status")
    public String status(){
        return "Greeting from server : instance-2";
    }
}
