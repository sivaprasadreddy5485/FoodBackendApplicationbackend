package com.foodbackendapplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foodbackendapplication.entity.Coupon;
import com.foodbackendapplication.entity.FoodItem;
import com.foodbackendapplication.repository.CouponRepository;
import com.foodbackendapplication.repository.FoodRepository;

@Service
public class FoodService {
@Autowired
private FoodRepository repository;

@Autowired
private CouponRepository couponRepository;

	public List<FoodItem> savedfood(List<FoodItem> foodItem) {
		// TODO Auto-generated method stub
		return repository.saveAll(foodItem);
	}

	public List<FoodItem> getAllFoods() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	public List<FoodItem> getByCategory(String category) {
		// TODO Auto-generated method stub
		System.out.println("");
		return repository.findByCategoryIgnoreCase(category);	
		}

	public List<Coupon> savedAllCoupons(List<Coupon> coupons) {
		
		return couponRepository.saveAll(coupons);
	}

	public Coupon applyCoupon(String code, Double totalAmount) {
	Coupon coupon=	couponRepository.findByCodeIgnoreCase(code);
	if(coupon==null) {
		return null;
		
	}
	if (totalAmount < coupon.getMinimumAmount()) {
        return null;
    }
		return coupon;
	}
	}

