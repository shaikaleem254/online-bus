package com.quantum.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quantum.entity.Bus;
import com.quantum.repository.BusRepository;



@Service
public class BusService {

    @Autowired
    private BusRepository repo;

    public List<Bus> searchBus(String source, String destination) {
        return repo.findBySourceAndDestination(source, destination);
    }

    public void addBus(Bus bus) {
        repo.save(bus);
    }

    public Bus getBus(int id) {
        return repo.findById(id).get();
    }
}