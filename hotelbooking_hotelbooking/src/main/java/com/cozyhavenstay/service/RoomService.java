package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Room;
import java.util.List;

public interface RoomService {
    Room addRoom(Room room);
    Room getRoomById(Long id);
    List<Room> getRoomsByHotel(Long hotelId);
    List<Room> getAvailableRooms();
    void updateRoomAvailability(Long id, boolean available);
    void deleteRoom(Long id);
}
