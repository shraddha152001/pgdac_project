package com.eatomate.service;

import java.util.List;

import com.eatomate.entity.Food;
import com.eatomate.entity.Review;
import com.eatomate.entity.User;

public interface ReviewService {
	
	Review addReview(Review review);
	
	List<Review> fetchFoodReviews(List<Food> products);

	List<Review> fetchRestaurantFoodReview(User restaurant);
	
}
