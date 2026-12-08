package com.javadeveloper.productmanagementsystem.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.javadeveloper.productmanagementsystem.entity.ProductManagementSystem;

@Repository
public interface ProductmanagementsystemRepo extends JpaRepository<ProductManagementSystem,Long>{


	public abstract List<ProductManagementSystem> findByBrand(String brand);

}
