package com.example.monitor.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.example.monitor.repository.*;
import com.example.monitor.entity.*;

@Component
public class HealthCheckJob {

    private final ServiceRepository serviceRepo;
    private final StatusRepository statusRepo;
    private final RestTemplate rest = new RestTemplate();

    public HealthCheckJob(ServiceRepository s, StatusRepository st) {
        serviceRepo = s;
        statusRepo = st;
    }

    @Scheduled(cron = "0 */1 * * * *")
    public void check() {
        serviceRepo.findAll().forEach(s -> {
            try {
                String body = rest.getForObject(s.getUrl(), String.class);
                statusRepo.save(new ServiceStatus(s.getId(), body.contains("UP") ? "UP" : "DOWN"));
            } catch (Exception e) {
                statusRepo.save(new ServiceStatus(s.getId(), "ERROR"));
            }
        });
    }
}
