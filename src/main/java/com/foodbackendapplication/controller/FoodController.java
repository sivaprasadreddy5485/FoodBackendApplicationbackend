package com.foodbackendapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foodbackendapplication.entity.Coupon;
import com.foodbackendapplication.entity.FoodItem;
import com.foodbackendapplication.service.FoodService;

@RestController
@RequestMapping("/foods")
@CrossOrigin("*")
public class FoodController {
	
	@Autowired
	private FoodService service;
	
	@PostMapping("/saveditems")
	public ResponseEntity<List<FoodItem>> saveFood(@RequestBody List<FoodItem> foodItem){
	List<FoodItem> items =	service.savedfood(foodItem);
	return ResponseEntity.ok(items);
	}
	
	@GetMapping("/getallitems")
	public List<FoodItem> getAllItems(){
		return service.getAllFoods();
	}
	
	@GetMapping("/category/{category}")
	public List<FoodItem> getByCategory(@PathVariable String category){
		return service.getByCategory(category);
	}
	@PostMapping("/coupons")
	public ResponseEntity<List<Coupon>> couponsSaved(@RequestBody List<Coupon> coupons){
	List<Coupon> couponssaved =	 service.savedAllCoupons(coupons);
	
	return ResponseEntity.ok(couponssaved);
	}

	@GetMapping("/apply")
	 public Coupon applyCoupon(
	            @RequestParam String code,
	            @RequestParam Double totalAmount) {

	        return service.applyCoupon(code, totalAmount);
	    }
}
