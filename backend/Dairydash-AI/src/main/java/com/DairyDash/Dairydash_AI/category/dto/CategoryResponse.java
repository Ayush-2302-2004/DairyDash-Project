package com.DairyDash.Dairydash_AI.category.dto;
import java.time.LocalDateTime;

public record CategoryResponse(
		Long id,
		String name,
		String description,
		Boolean active,
		LocalDateTime createdAt) {
		
		
}
