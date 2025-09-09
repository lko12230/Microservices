package com.user.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.user.entities.Hotel;

@FeignClient(name = "HOTEL")
public interface HotelService {
	
@GetMapping("/hotel/{hotelId}")
Hotel getHoltelInfo(@PathVariable("hotelId") long l);
}
