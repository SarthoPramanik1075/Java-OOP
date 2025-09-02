package com.hoga.demo.service;

import com.hoga.demo.model.Room;
import com.hoga.demo.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepo;

    public Room addRoom(Room room) {
        return roomRepo.save(room);
    }

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public List<Room> filterRooms(String location, String type) {
        return roomRepo.findByLocationContainingAndTypeContaining(location, type);
    }
}

