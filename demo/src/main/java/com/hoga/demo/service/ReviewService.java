package com.hoga.demo.service;


import com.hoga.demo.model.*;
import com.hoga.demo.repository.ReviewRepository;
import com.hoga.demo.repository.RoomRepository;
import com.hoga.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hoga.demo.model.User;
import com.hoga.demo.model.Room;


import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private RoomRepository roomRepo;

    @Autowired
    private UserRepository userRepo;

    public String submitReview(Long renterId, Long roomId, int rating, String comment) {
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
        return "Review submitted successfully";
    }

    public List<Review> getReviewsByRoom(Long roomId) {
        return reviewRepo.findByRoomId(roomId);
    }

    public double getAverageRating(Long roomId) {
        List<Review> reviews = reviewRepo.findByRoomId(roomId);
        return reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }
}
