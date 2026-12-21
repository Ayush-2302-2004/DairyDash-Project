//In this Controller we call the Create,delete like operations

package com.DairyDash.Dairydash_AI.category;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.DairyDash.Dairydash_AI.category.dto.CategoryRequest;
import com.DairyDash.Dairydash_AI.category.dto.CategoryResponse;
import com.DairyDash.Dairydash_AI.category.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
		private final CategoryService service;

		public CategoryController(CategoryService service) {
			super();
			this.service = service;
		}
		//Create
		@PostMapping
		@ResponseStatus(HttpStatus.CREATED)
		public CategoryResponse create(@Valid @RequestBody  CategoryRequest request) {
			return service.create(request);
		}
		//GET all
		@GetMapping
		public List<CategoryResponse> getAll(){
			return service.getAll();
		}
		//Get id
		@GetMapping ("/{id}")
		public CategoryResponse getById(@PathVariable Long id) {
			return service.getById(id);
		}
		//UPdate 
		@PutMapping("/{id}")
		public CategoryResponse update(@PathVariable Long id,@RequestBody @Valid CategoryRequest request) {
			return service.update(id, request);
		}
		
		//Delete 
		@DeleteMapping("/{id}")
		@ResponseStatus(HttpStatus.NO_CONTENT)
		public void delete(@PathVariable Long id) {
			service.delete(id);
		}
}
