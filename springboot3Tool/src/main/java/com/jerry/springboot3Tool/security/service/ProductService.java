package com.jerry.springboot3Tool.security.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jerry.springboot3Tool.security.entity.Product;
import com.jerry.springboot3Tool.security.repo.ProductRepo;

@Service
public class ProductService {
	@Autowired
	private ProductRepo productRepo;
	
	public Optional<Product> findById(Integer id) {
		return productRepo.findById(id);
	}
	
	public void deleteById(Integer id) {
		productRepo.deleteById(id);
	}
}
