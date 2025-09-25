package com.cozyhavenstay.service.impl;

import com.cozyhavenstay.entity.Room;
import com.cozyhavenstay.entity.Hotel;
import com.cozyhavenstay.repository.RoomRepository;
import com.cozyhavenstay.repository.HotelRepository;
import com.cozyhavenstay.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    @Override
    public List<Room> getRoomsByHotel(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElse(null);
        if (hotel != null) {
            return roomRepository.findByHotel(hotel);
        }
        return null;
    }

    @Override
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailable(true);
    }

    @Override
    public void updateRoomAvailability(Long id, boolean available) {
        Room room = roomRepository.findById(id).orElse(null);
        if (room != null) {
            room.setAvailable(available);
            roomRepository.save(room);
        }
    }

    @Override
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}
