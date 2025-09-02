package com.hoga.demo.controller;

import com.hoga.demo.model.Room;
import com.hoga.demo.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @PostMapping("/post")
    public ResponseEntity<Room> postRoom(@RequestBody Room room) {
        return ResponseEntity.ok(roomService.addRoom(room));
    }

    @GetMapping("/all")
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/filter")
    public List<Room> filterRooms(@RequestParam String location, @RequestParam String type) {
        return roomService.filterRooms(location, type);
    }
}

