package com.kunal.nit.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kunal.nit.model.Category;
import com.kunal.nit.repository.CategoryRepository;
import com.kunal.nit.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public Category saveCategory(Category category) {
		
		return categoryRepository.save(category);
	}

	@Override
	public List<Category> getAllCategory() {
	
		return categoryRepository.findAll();
	}

	@Override
	public Boolean exitsCategory(String name) {
		
		return categoryRepository.existsByName(name) ;
	}

}
