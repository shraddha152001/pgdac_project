package com.eatomate.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eatomate.entity.RestaurantTable;
import com.eatomate.entity.User;

@Repository
public interface TableDao extends JpaRepository<RestaurantTable, Integer> {

	List<RestaurantTable> findByStatus(String status);
	
	List<RestaurantTable> findByRestaurantAndStatus(User restaurant, String status);

}
