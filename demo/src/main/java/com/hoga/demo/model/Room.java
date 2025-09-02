package com.hoga.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.ManyToOne;


@Entity
public class Room {
    @Id @GeneratedValue
    private Long id;

    private String title;
    private double rent;
    private String location;
    private String type;
    private boolean available;

    @ManyToOne
    private User provider;

    private String imageUrl;
}

