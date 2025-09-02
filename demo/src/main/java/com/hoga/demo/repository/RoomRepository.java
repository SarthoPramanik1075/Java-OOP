package com.hoga.demo.repository;


import com.hoga.demo.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByLocationContainingAndTypeContaining(String location, String type);
}
