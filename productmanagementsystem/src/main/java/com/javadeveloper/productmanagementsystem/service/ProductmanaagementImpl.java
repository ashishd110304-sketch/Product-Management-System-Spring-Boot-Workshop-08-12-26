package com.javadeveloper.productmanagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javadeveloper.productmanagementsystem.entity.ProductManagementSystem;
import com.javadeveloper.productmanagementsystem.repo.ProductmanagementsystemRepo;

//Implementing Business Logics in Service Layer
@Service
public class ProductmanaagementImpl implements ProductmanagementsystemService {

	@Autowired
	ProductmanagementsystemRepo productmanagementsystemRepo;
	
	@Override
	public ProductManagementSystem createProduct(ProductManagementSystem productManagementSystem) {
		// TODO Auto-generated method stub
		return productmanagementsystemRepo.save(productManagementSystem);//Insertion
	}

	@Override
	public List<ProductManagementSystem> getAllproducts() {
		// TODO Auto-generated method stub
		return productmanagementsystemRepo.findAll();//Reading all the  rows 
	}

	@Override
	public ProductManagementSystem getproduct(Long productId) {
		// TODO Auto-generated method stub
		return productmanagementsystemRepo.findById(productId).get();//read the product by ID
	}

	@Override
	public List<ProductManagementSystem> getproduct(String brand) {
		// TODO Auto-generated method stub
		return productmanagementsystemRepo.findByBrand(brand);
	}

	@Override
	public ProductManagementSystem updateProduct(ProductManagementSystem productManagementSystem, Long productId) {
		// TODO Auto-generated method stub
		ProductManagementSystem dbproductManagementSystem =getproduct(productId);
		dbproductManagementSystem.setProductName(productManagementSystem.getProductName());
		dbproductManagementSystem.setBrand(productManagementSystem.getBrand());
		dbproductManagementSystem.setPrice(productManagementSystem.getPrice());
		dbproductManagementSystem.setQuantity(productManagementSystem.getQuantity());
		dbproductManagementSystem.setColor(productManagementSystem.getColor());
		dbproductManagementSystem.setDescription(productManagementSystem.getDescription());
		dbproductManagementSystem.setWarrantyPeriod(productManagementSystem.getWarrantyPeriod());
		dbproductManagementSystem.setManufactureDate(productManagementSystem.getManufactureDate());
		return productmanagementsystemRepo.save(dbproductManagementSystem);
	}

	@Override
	public void deleteProduct(Long productId) {
		productmanagementsystemRepo.deleteById(productId);
		// TODO Auto-generated method stub
		
	}

	

}
