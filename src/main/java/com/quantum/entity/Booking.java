package com.quantum.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int userId;
    private int busId;

    private String passengerName;
    private int age;
    private String gender;

    private String seatNo;
    private String status;
    private double price;
}