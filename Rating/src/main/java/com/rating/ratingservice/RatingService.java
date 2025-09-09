package com.rating.ratingservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rating.entities.Rating;
import com.rating.exceptionhandler.ResourceNotFoundException;
import com.rating.ratingrepository.RatingRespository;

@Service
public class RatingService {
	@Autowired
	private RatingRespository ratingRespository;
public Rating create_rating(Rating rating)
{
	Rating rating1 = ratingRespository.save(rating);
	return rating1;
}

public List<Rating> findRatingsByUserId(long userId) {
    List<Rating> ratings = ratingRespository.findByUserId(userId);
//    if (ratings == null || ratings.isEmpty()) {
//        throw new ResourceNotFoundException("RATINGS NOT FOUND FOR USER ID " + userId);
//    }
    return ratings;
}
}
