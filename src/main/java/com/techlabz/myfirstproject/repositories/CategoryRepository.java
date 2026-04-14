package com.techlabz.myfirstproject.repositories;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.techlabz.myfirstproject.entities.Category;

@Component
public class CategoryRepository {
	
	private Map<Long, Category> map;
	
	public void save(Category obj) {
		
	}
	
	public Category findById(Long id) {
		return null;
	}

	public List<Category> findAll(){
		return null;
	}
}
