package com.quantum.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.quantum.entity.Bus;
import com.quantum.service.BusService;

@Controller
public class AdminController {

    @Autowired
    private BusService busService;

    @GetMapping("/addBus")
    public String addBusPage() {
        return "addBus";
    }

    @PostMapping("/addBus")
    public String addBus(Bus bus) {
        busService.addBus(bus);
        return "redirect:/home";
    }
}