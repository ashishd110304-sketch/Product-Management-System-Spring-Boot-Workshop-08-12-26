package com.javadeveloper.productmanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javadeveloper.productmanagementsystem.entity.ProductManagementSystem;
import com.javadeveloper.productmanagementsystem.service.ProductmanagementsystemService;

//Creating Mapping
//http://localhost:1122/product/getproducts
@RestController
@RequestMapping("/product")
public class ProductmanagementsystemController {

	@Autowired
	ProductmanagementsystemService productmanagementsystemService;
	
	@PutMapping("/update/{productId}")
	ProductManagementSystem updateProduct(@PathVariable Long productId,@RequestBody ProductManagementSystem productManagementSystem){
		return productmanagementsystemService.updateProduct(productManagementSystem,productId);
	}
	
	@DeleteMapping("/del/{productId}")
	String deleteProduct(@PathVariable Long productId) {
		productmanagementsystemService.deleteProduct(productId);
		return "Product with Id "+productId +"Delete successfully";
	}
	
	@GetMapping("/getproducts")
	List<ProductManagementSystem>getallproducts(){
		return productmanagementsystemService.getAllproducts();
	}
	//http://localhost:1122/product/getproduct/5
	@GetMapping("getproduct/{productId}")
	ProductManagementSystem getproduct(@PathVariable Long productId){
		return productmanagementsystemService.getproduct(productId);
	}
	
	//http://localhost:1122/product/getproduct/brand/Apple
		@GetMapping("getproduct/brand/{brand}")
		List<ProductManagementSystem> getproduct(@PathVariable String brand){
			return productmanagementsystemService.getproduct(brand);
		}
		
	
	
	@GetMapping("/hello")
	String hello123(){
		return "Spring Boot is more Simple than corejava";
	}
	
	@PostMapping("/create")
	ProductManagementSystem createProduct(@RequestBody ProductManagementSystem productManagementSystem) {
		return productmanagementsystemService.createProduct(productManagementSystem);
	}
	
	
	
}
