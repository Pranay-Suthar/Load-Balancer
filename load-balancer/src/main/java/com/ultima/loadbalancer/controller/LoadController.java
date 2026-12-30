package com.ultima.loadbalancer.controller;

import com.ultima.loadbalancer.service.LoadBalancerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/load")
public class LoadController {

    private final LoadBalancerService service;

    public LoadController(LoadBalancerService service) {
        this.service = service;
    }

    @GetMapping("/status")
    public String status(){
        return service.fwdRequest("/load/status");
    }
}
