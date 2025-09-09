package com.hotel.hotelservice;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.entities.Hotel;
import com.hotel.exception.ResourceNotFoundException;
import com.hotel.hotelrepository.HotelRepository;

@Service
public class HotelService {
	@Autowired
	private HotelRepository hotelRepository;
public Hotel create_hotel(Hotel hotel)
{
	Hotel hotel1 = hotelRepository.save(hotel);
	return hotel1;
}

public Hotel findHotelByHotelId(long hotelId)
{
	Optional<Hotel> hotel1 = hotelRepository.findById(hotelId);
	if(hotel1.isEmpty())
	{
		throw new ResourceNotFoundException("HOTEL NOT FOUND WITH THIS HOTEL ID "+hotelId);
	}
	return hotel1.get();
}
}
