package com.ultima.loadbalancer.service;

import com.ultima.loadbalancer.model.Server;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class LoadBalancerService {

    private final List<Server> servers = List.of(new Server("http://localhost:8081"));

    private final AtomicInteger counter = new AtomicInteger(0);

    private final RestClient client;

    public LoadBalancerService(RestClient client) {
        this.client = client;
    }

    public String fwdRequest(String path){
        int idx = counter.getAndIncrement() % servers.size();
        Server server = servers.get(idx);

        return client.get().uri(server.getUri() + path).retrieve().body(String.class);
    }
}
