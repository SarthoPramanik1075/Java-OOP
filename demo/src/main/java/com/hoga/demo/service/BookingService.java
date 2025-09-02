package com.hoga.demo.service;



import com.hoga.demo.model.*;
import com.hoga.demo.repository.BookingRepository;
import com.hoga.demo.repository.RoomRepository;
import com.hoga.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private UserRepository userRepo;

    public String createBooking(Long renterId, Long roomId) {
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
        return "Booking requested successfully";
    }

    public String respondBooking(Long bookingId, String action) {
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
        return "Booking " + booking.getStatus().name();
    }

    public List<Booking> getBookingsByRenter(Long renterId) {
        return bookingRepo.findByRenterId(renterId);
    }
}
