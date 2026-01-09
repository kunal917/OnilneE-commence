package com.kunal.nit.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kunal.nit.model.Category;
@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
	
	public Boolean existsByName(String name);

}
