package com.hoga.demo.dto;


public class ReviewDTO {
    private Long id;
    private Long renterId;
    private Long roomId;
    private int rating;
    private String comment;

    // Constructors
    public ReviewDTO() {}

    public ReviewDTO(Long id, Long renterId, Long roomId, int rating, String comment) {
        this.id = id;
        this.renterId = renterId;
        this.roomId = roomId;
        this.rating = rating;
        this.comment = comment;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRenterId() {
        return renterId;
    }

    public void setRenterId(Long renterId) {
        this.renterId = renterId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
