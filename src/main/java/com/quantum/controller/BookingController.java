package com.quantum.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.quantum.entity.Booking;
import com.quantum.entity.Bus;
import com.quantum.entity.User;
import com.quantum.service.BookingService;
import com.quantum.service.BusService;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BusService busService;

    // Passenger details page
    @GetMapping("/passenger/{busId}")
    public String passengerPage(@PathVariable int busId, Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if(user == null) {
            return "redirect:/";
        }

        model.addAttribute("busId", busId);
        model.addAttribute("booking", new Booking());
        return "passenger";
    }

    // Book ticket
    @PostMapping("/book")
    public String book(Booking booking, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if(user == null) {
            return "redirect:/"; // go to login if session missing
        }

        booking.setUserId(user.getId());

        Bus bus = busService.getBus(booking.getBusId());
        booking.setPrice(bus.getPrice());
        booking.setStatus("BOOKED");

        bookingService.bookTicket(booking);

        return "redirect:/history";
    }

    // Booking history
    @GetMapping("/history")
    public String history(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("bookings",
                bookingService.history(user.getId()));
        return "history";
    }

    // Cancel ticket
    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable int id) {
        bookingService.cancelTicket(id);
        return "redirect:/history";
    }
}