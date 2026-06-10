package com.foodbackendapplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foodbackendapplication.entity.FoodItem;

@Repository
public interface FoodRepository  extends JpaRepository<FoodItem, Long>{
	List<FoodItem> findByCategoryIgnoreCase(String category);
}
