package com.kunal.nit.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kunal.nit.model.Category;
import com.kunal.nit.service.CategoryService;





@Controller
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	private CategoryService categoryService;
	
	
      @GetMapping("/")
	public String index() {
		return "admin/index";
	} 
	
	@GetMapping("/loadAddProduct")
	public String loadaddproduct() {
		return "admin/addproduct";
	} 
	@GetMapping("/category")
	public String category(Model m) {

	   
	    m.addAttribute("categories", categoryService.getAllCategory());
	    return "admin/categories";
	}

	
	
	
	
	
	@PostMapping("/saveCategory")
	public String saveCategory(
	        @ModelAttribute Category category,
	        @RequestParam("file") MultipartFile file,
	        RedirectAttributes redirectAttributes) throws IOException {

	    String imageName = file.isEmpty() ? "default.jpg" : file.getOriginalFilename();
	    category.setImageName(imageName);

	    if (categoryService.exitsCategory(category.getName())) {
	        redirectAttributes.addFlashAttribute("errorMsg", "Category already exists");
	        return "redirect:/admin/category";
	    }

	    //  External upload directory (IMPORTANT)
	    Path uploadDir = Paths.get("D:/uploads/categories");

	    //  Create directory if not exists
	    if (!Files.exists(uploadDir)) {
	        Files.createDirectories(uploadDir);
	    }

	    //  Save file
	    Path filePath = uploadDir.resolve(imageName);
	    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

	    categoryService.saveCategory(category);
	    redirectAttributes.addFlashAttribute("successMsg", "Saved Successfully");

	    return "redirect:/admin/category";
	}

	

	
}
