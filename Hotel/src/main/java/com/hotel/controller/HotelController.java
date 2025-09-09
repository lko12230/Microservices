package com.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entities.Hotel;
import com.hotel.hotelservice.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

	@Autowired
	private HotelService hotelservice;
	
	@PostMapping("/create_hotel")
	public ResponseEntity<?> create_hotel(@RequestBody Hotel hotel)
	{
	Hotel hotel1 = hotelservice.create_hotel(hotel);
	return ResponseEntity.status(HttpStatus.CREATED).body(hotel1);
	}
	
	@GetMapping("/{hotelId}")
	public ResponseEntity<?> getHotelByHotelId(@PathVariable long hotelId)
	{
		Hotel hotel1 = hotelservice.findHotelByHotelId(hotelId);
		return ResponseEntity.ok(hotel1);
	}
}
