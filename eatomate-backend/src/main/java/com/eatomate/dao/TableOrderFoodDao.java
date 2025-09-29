package com.eatomate.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eatomate.entity.TableOrder;
import com.eatomate.entity.TableOrderFood;

@Repository
public interface TableOrderFoodDao extends JpaRepository<TableOrderFood, Integer> {
	
	List<TableOrderFood> findByTableOrder(TableOrder tableOrder);

}
