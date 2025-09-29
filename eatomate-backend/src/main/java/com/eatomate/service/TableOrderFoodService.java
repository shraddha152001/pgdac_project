package com.eatomate.service;

import java.util.List;

import com.eatomate.entity.TableOrder;
import com.eatomate.entity.TableOrderFood;

public interface TableOrderFoodService {

	TableOrderFood add(TableOrderFood tableOrderFood);

	TableOrderFood update(TableOrderFood tableOrderFood);

	TableOrderFood getById(int id);
	
	List<TableOrderFood> getByTableOrder(TableOrder tableOrder);

}
