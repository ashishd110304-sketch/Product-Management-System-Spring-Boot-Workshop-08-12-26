package com.javadeveloper.productmanagementsystem.service;

import java.util.List;

import com.javadeveloper.productmanagementsystem.entity.ProductManagementSystem;

//interface tells what to do -declaration
public interface ProductmanagementsystemService {

	//create a Product
	public abstract ProductManagementSystem createProduct(ProductManagementSystem productManagementSystem);
	
	//read ALL Products
	 public abstract List<ProductManagementSystem>getAllproducts();  
	
	//read the product by Id
	 public abstract ProductManagementSystem getproduct(Long productId);
	
	//read the product by brand
	 public abstract List<ProductManagementSystem> getproduct(String brand);
	
	
	//update product
	 public abstract ProductManagementSystem updateProduct(ProductManagementSystem productManagementSystem,Long productId);
	
	//delete product
	public abstract void deleteProduct(Long productId);

	

	
}
