package com.example.monitor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ServiceStatus {
    @Id @GeneratedValue
    private Long id;
    private Long serviceId;
    private String status;
    private LocalDateTime checkedAt = LocalDateTime.now();

    public ServiceStatus() {}
    public ServiceStatus(Long sid, String st) {
        serviceId = sid;
        status = st;
    }
}
