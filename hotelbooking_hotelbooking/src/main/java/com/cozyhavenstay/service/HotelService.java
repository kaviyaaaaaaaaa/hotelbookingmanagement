package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Hotel;
import java.util.List;

public interface HotelService {
    Hotel addHotel(Hotel hotel);
    Hotel getHotelById(Long id);
    List<Hotel> getHotelsByLocation(String location);
    List<Hotel> getAllHotels();
    void deleteHotel(Long id);
}
