package com.DairyDash.Dairydash_AI.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//this record checks 
public record CategoryRequest(
		@NotBlank (message = "Catgory name is must!")
		@Size(min = 2,max = 100,message = "category name must be 2 to 100 charachter long")
		String name,
		
		@Size(max = 500,message = "Description cannot be  longer than 500 charachter long")
		String description,
		Boolean active
		) {
		
}
