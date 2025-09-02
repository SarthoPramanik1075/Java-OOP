package com.hoga.demo.controller;



import com.hoga.demo.model.*;
import com.hoga.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private UserRepository userRepo;

    // Renter submits a review
    @PostMapping("/submit")
    public String submitReview(@RequestParam Long renterId,
                               @RequestParam Long roomId,
                               @RequestParam int rating,
                               @RequestParam String comment) {

        Optional<User> renterOpt = userRepo.findById(renterId);
        Optional<Room> roomOpt = roomRepo.findById(roomId);

        if (renterOpt.isEmpty() || roomOpt.isEmpty()) {
            return "Invalid renter or room";
        }

        Review review = new Review();
        review.setRenter(renterOpt.get());
        review.setRoom(roomOpt.get());
        review.setRating(rating);
        review.setComment(comment);

        reviewRepo.save(review);
        return "Review submitted!";
    }

    // Get all reviews for a room
    @GetMapping("/room/{roomId}")
    public List<Review> getReviewsByRoom(@PathVariable Long roomId) {
        return reviewRepo.findByRoomId(roomId);
    }

    // Get average rating for a room
    @GetMapping("/room/{roomId}/average")
    public double getAverageRating(@PathVariable Long roomId) {
        List<Review> reviews = reviewRepo.findByRoomId(roomId);
        return reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }
}

