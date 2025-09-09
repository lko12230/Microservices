package com.rating.ratingrepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.rating.entities.Rating;

public interface RatingRespository extends JpaRepository<Rating, String>{

	@Query("select r from Rating r where id = ?1")
	public List<Rating> findByUserId(long id);
}
