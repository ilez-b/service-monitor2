package com.example.monitor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.monitor.entity.MonitoredService;

public interface ServiceRepository extends JpaRepository<MonitoredService, Long> {}
