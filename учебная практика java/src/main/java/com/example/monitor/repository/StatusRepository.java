package com.example.monitor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.monitor.entity.ServiceStatus;

public interface StatusRepository extends JpaRepository<ServiceStatus, Long> {}
