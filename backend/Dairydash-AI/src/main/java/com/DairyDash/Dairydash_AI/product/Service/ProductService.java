package com.DairyDash.Dairydash_AI.product.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.DairyDash.Dairydash_AI.category.entity.Category;
import com.DairyDash.Dairydash_AI.category.repository.CategoryRepository;
import com.DairyDash.Dairydash_AI.product.Repository.ProductRepository;
import com.DairyDash.Dairydash_AI.product.dto.ProductRequest;
import com.DairyDash.Dairydash_AI.product.dto.ProductResponse;
import com.DairyDash.Dairydash_AI.product.entity.Product;



@Service
@Transactional
public class ProductService {
			private final ProductRepository productRepository;
			private final CategoryRepository categoryRepository;
			
			public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
				super();
				this.productRepository = productRepository;
				this.categoryRepository = categoryRepository;
			}
			
			//Create Product
			public ProductResponse create(ProductRequest request) {
				String sku = request.sku().trim();
				if (productRepository.existBySkuIgnoreCase(sku)) {
					throw new IllegalArgumentException("Product with this sku already exist");
					
				}
				
				Product product = new Product();
				
			
			applyRequest(product, request,sku);
			
			return ToResponse(productRepository.save(product));
			}
			
			//Get all product
			List<ProductResponse> getAll(Long categoryId){
				List<Product> products = categoryId==null ? productRepository.findAll():productRepository.findByCategory_Id(categoryId);
				return products.stream()
						.map(this::toResponse)
						.toList();
			}
			//Get product by Id
			@Transactional(readOnly = true)
			public ProductResponse getById(Long id) {
				return toResponse(findProduct( id));
			}
			
			//Get product
			public ProductResponse update(Long id,ProductRequest request) {
				Product product = findProduct(id);
				String sku=request.sku().trim();
				boolean skuChanged = !product.getSku().equalsIgnoreCase(sku);
				if (skuChanged && productRepository.existBySkuIgnoreCase(sku)) {
					throw new IllegalArgumentException("Product with this sku cannot be changed");
				}
				
				applyRequest(product, request,sku);
				return ToResponse(productRepository.save(product));
				
				
				//Delete Product
				public void delete(Long id) {
					Product product = findProduct(id);
					productRepository.delete(product);
				}
				
				private void applyRequest(Product product , ProductRequest request, String sku) {
					Category category = categoryRepository.findById(request.category_Id())
							.orElseThrow(()->new IllegalArgumentException("Category not found:" +request.category_Id()));
				if (!category.isActive()) {
					throw new IllegalArgumentException("Category is not Active");
				}
				product.setSku(sku);
				product.setName(request.name().trim());
				product.setDescription(request.description());
				product.setPrize(request.price());
				product.setUnit(request.unit().trim());
				product.setCategory(category);
				if (request.active() !=null) {
					product.setActive(request.active());
				}
				else if (product.getId() == null) {
					product.setActive(true);
				}
				}
				
				private Product findProduct(Long id) {
					return productRepository.findById(id)
							.orElseThrow(()->new IllegalArgumentException("Product not Found"+ id));
					
				}
				
				private ProductResponse  toResponse(Product product) {
					return new ProductResponse(
							product.getId(),
							product.getSku(),
							product.getName(),
							product.getDescription(),
							product.getPrize(),
							product.getUnit(),
							product.isActive(),
							product.getCategory().getName(),
							product.getCreatedAt()
							);
				}
			}
}
