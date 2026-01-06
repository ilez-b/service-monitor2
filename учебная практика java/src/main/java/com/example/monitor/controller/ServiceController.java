package com.example.monitor.controller;

import org.springframework.web.bind.annotation.*;
import com.example.monitor.entity.MonitoredService;
import com.example.monitor.repository.ServiceRepository;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceRepository repo;

    public ServiceController(ServiceRepository r) {
        repo = r;
    }

    @PostMapping
    public MonitoredService add(@RequestBody MonitoredService s) {
        return repo.save(s);
    }
}
