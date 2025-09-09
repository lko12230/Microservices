package com.user.entities;

import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rating {

	private long id;
	private long hotelid;
	private String hotelfeedback;
	private String hotelname;
	private String rating;
	@Transient
	private Hotel hotel;
}