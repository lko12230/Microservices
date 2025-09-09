package com.user.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.user.entities.Rating;

@FeignClient(name = "RATING")
public interface RatingService {

	@GetMapping("/rating/{userId}")
	List<Rating> ratingList(@PathVariable("userId") long l);
}
