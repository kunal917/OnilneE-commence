package com.kunal.nit.service;

import com.kunal.nit.model.Category;
import java.util.List;

public interface CategoryService {
	
	public Boolean exitsCategory(String name);
	public Category saveCategory(Category category);
	public List<Category> getAllCategory();
	
	

}
