package com.quantum.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.quantum.entity.Bus;
import com.quantum.service.BusService;

@Controller
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping("/searchPage")
    public String searchPage() {
        return "search";
    }

    @GetMapping("/search")
    public String search(String source, String destination, Model model) {

        List<Bus> buses = busService.searchBus(source, destination);
        model.addAttribute("buses", buses);

        return "buses";
    }
}