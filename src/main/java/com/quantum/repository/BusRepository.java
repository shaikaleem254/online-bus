package com.quantum.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quantum.entity.Bus;


public interface BusRepository extends JpaRepository<Bus, Integer> {
    List<Bus> findBySourceAndDestination(String source, String destination);
}