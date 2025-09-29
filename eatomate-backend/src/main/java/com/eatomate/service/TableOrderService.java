package com.eatomate.service;

import java.util.List;

import com.eatomate.entity.RestaurantTable;
import com.eatomate.entity.TableOrder;
import com.eatomate.entity.User;

public interface TableOrderService {
	
	TableOrder add(TableOrder tableOrder);

	TableOrder update(TableOrder tableOrder);

	TableOrder getById(int id);
	
	List<TableOrder> getByTable(RestaurantTable table);
	
	List<TableOrder> getByRestaurant(User restaurant);
	
	List<TableOrder> getByRestaurantAndOrderId(User restaurant, String orderId);

}
