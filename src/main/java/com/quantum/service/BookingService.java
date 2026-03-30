package com.quantum.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quantum.entity.Booking;
import com.quantum.repository.BookingRepository;



@Service
public class BookingService {

    @Autowired
    private BookingRepository repo;

    public void bookTicket(Booking booking) {
        booking.setStatus("BOOKED");
        repo.save(booking);
    }

    public List<Booking> history(int userId) {
        return repo.findByUserId(userId);
    }

    public void cancelTicket(int id) {
        Booking b = repo.findById(id).get();
        b.setStatus("CANCELLED");
        repo.save(b);
    }
}