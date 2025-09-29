package com.eatomate.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eatomate.entity.RestaurantTable;
import com.eatomate.entity.TableOrder;
import com.eatomate.entity.User;

@Repository
public interface TableOrderDao extends JpaRepository<TableOrder, Integer> {
	
	List<TableOrder> findByTable(RestaurantTable table);
	
	List<TableOrder> findByRestaurantAndOrderIdContainingIgnoreCase(User restaurant, String orderId);
	
	List<TableOrder> findByRestaurantOrderByIdDesc(User restaurant);

}
