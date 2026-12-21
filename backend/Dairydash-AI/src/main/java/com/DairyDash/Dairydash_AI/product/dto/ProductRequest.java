//Ane vale products ko validate karega

package com.DairyDash.Dairydash_AI.product.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(
		@NotBlank(message = "Sku is required")
		@Size(max = 50,message = "Sku cannot excced 50 words")
		String sku,
		
		@NotBlank(message = "name is required")
		@Size(max = 150,message = "name cannot excced 150 words")
		String name,
		
		@Size(max = 550,message = "Description cannot excced 550 words")
		String description,
		
		@NotNull(message = "Price is required")
		@DecimalMin(value = "0.00",message = "Price cannot be negative")
		BigDecimal price,
		
		@NotBlank(message = "unit is required")
		@Size(max=50,message = "unit cannot be longer than 50")
		String unit,
		boolean active,
		
		@NotNull(message = "Category id is required")
		Long category_Id

		) {
		
}
