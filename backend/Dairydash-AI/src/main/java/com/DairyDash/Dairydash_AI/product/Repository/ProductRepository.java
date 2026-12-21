package com.DairyDash.Dairydash_AI.product.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DairyDash.Dairydash_AI.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	
	Boolean existBySkuIgnoreCase(String sku);
	List<Product> findByCategory_Id(Long categoryId);
}
