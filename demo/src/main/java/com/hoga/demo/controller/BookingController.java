package com.hoga.demo.controller;


import com.hoga.demo.model.*;
import com.hoga.demo.repository.BookingRepository;
import com.hoga.demo.repository.RoomRepository;
import com.hoga.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoomRepository roomRepo;

    // Renter sends booking request
    @PostMapping("/request")
    public String requestBooking(@RequestParam Long renterId, @RequestParam Long roomId) {
        Optional<User> renterOpt = userRepo.findById(renterId);
        Optional<Room> roomOpt = roomRepo.findById(roomId);

        if (renterOpt.isEmpty() || roomOpt.isEmpty()) {
            return "Invalid renter or room ID";
        }

        Booking booking = new Booking();
        booking.setRenter(renterOpt.get());
        booking.setRoom(roomOpt.get());
        booking.setStatus(Status.PENDING);

        bookingRepo.save(booking);
        return "Booking request sent!";
    }

    // Provider accepts or declines
    @PutMapping("/respond")
    public String respondBooking(@RequestParam Long bookingId, @RequestParam String action) {
        Optional<Booking> bookingOpt = bookingRepo.findById(bookingId);

        if (bookingOpt.isEmpty()) return "Booking not found";

        Booking booking = bookingOpt.get();
        if ("approve".equalsIgnoreCase(action)) {
            booking.setStatus(Status.APPROVED);
        } else if ("decline".equalsIgnoreCase(action)) {
            booking.setStatus(Status.DECLINED);
        } else {
            return "Invalid action";
        }

        bookingRepo.save(booking);
        return "Booking " + booking.getStatus();
    }

    // View all bookings for renter
    @GetMapping("/renter/{id}")
    public List<Booking> getBookingsByRenter(@PathVariable Long id) {
        return bookingRepo.findByRenterId(id);
    }
}

