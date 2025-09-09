package com.user.servicelayer;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.entities.Hotel;
import com.user.entities.Rating;
import com.user.entities.User;
import com.user.exceptionhandler.ResourceNotFoundException;
import com.user.feignclient.HotelService;
import com.user.feignclient.RatingService;
import com.user.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private HotelService hotelService;
    
    @Autowired
    private RatingService ratingService;

    public User create_user(User user) {
        return userRepository.save(user);
    }

    public User getUserById(long id) {
        // 1) Load user (unwrap Optional)
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("USER NOT FOUND WITH THIS ID " + id));

        // 2) Call Rating service to get List<Rating> for this user
        List<Rating> ratingList = fetchRatingsForUser(id);

        // 3) For each rating fetch hotel and attach (safe)
        if (ratingList != null && !ratingList.isEmpty()) {
            for (Rating r : ratingList) {
                try {
//                    Hotel hotel = restTemplate.getForObject(
//                            "http://HOTELSERVICE/hotel/{hotelId}", Hotel.class, r.getHotelid());
                	Hotel hotel = hotelService.getHoltelInfo(r.getHotelid());
                	System.out.println("HOTEL INFO "+hotel);
                    r.setHotel(hotel); // requires Rating to have transient Hotel field
                } catch (Exception ex) {
                    // log and continue - don't fail entire flow if one hotel call fails
                    // e.g. logger.warn("Hotel fetch failed for id {}: {}", r.getHotelid(), ex.getMessage());
                    r.setHotel(null);
                }
            }
            user.setRatings(ratingList);
        } else {
            user.setRatings(Collections.emptyList());
        }

        return user;
    }

    public List<User> getAllUser() {
        List<User> allUsers = userRepository.findAll();
        if (allUsers == null || allUsers.isEmpty()) {
            return Collections.emptyList();
        }

        // For each user attach ratings + hotels (could be optimized later)
        for (User u : allUsers) {
            try {
                List<Rating> ratings = fetchRatingsForUser(u.getId());
                if (ratings != null && !ratings.isEmpty()) {
                    for (Rating r : ratings) {
                        try {
                            Hotel hotel = restTemplate.getForObject(
                                    "http://HOTEL/hotel/{hotelId}", Hotel.class, r.getHotelid());
                            r.setHotel(hotel);
                        } catch (Exception ex) {
                            // logger.warn("Hotel fetch failed for id {}: {}", r.getHotelid(), ex.getMessage());
                            r.setHotel(null);
                        }
                    }
                    u.setRatings(ratings);
                } else {
                    u.setRatings(Collections.emptyList());
                }
            } catch (Exception ex) {
                // If rating service fails for a user, attach empty list and continue
                // logger.warn("Ratings fetch failed for user {}: {}", u.getId(), ex.getMessage());
                u.setRatings(Collections.emptyList());
            }
        }

        return allUsers;
    }

    // helper to fetch ratings for a given user id (centralized)
    private List<Rating> fetchRatingsForUser(long userId) {
        try {
//            ResponseEntity<List<Rating>> response = restTemplate.exchange(
//                    "http://RATING/rating/{userId}",
//                    HttpMethod.GET,
//                    null,
//                    new ParameterizedTypeReference<List<Rating>>() {},
//                    userId
//            );
        	List<Rating> ratinglist = ratingService.ratingList(userId);
            return ratinglist;
        } catch (Exception ex) {
        	ex.getMessage();
            // logger.warn("Failed to fetch ratings for user {}: {}", userId, ex.getMessage());
            return Collections.emptyList(); // safe fallback
        }
    }
}
