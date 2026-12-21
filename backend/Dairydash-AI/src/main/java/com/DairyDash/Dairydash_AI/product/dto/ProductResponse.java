package com.DairyDash.Dairydash_AI.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
		Long id,
		String sku,
		String name,
		String description,
		BigDecimal price,
		String unit,
		boolean active,
		Long category_Id,
		String categoryName,
		LocalDateTime createdAt
		) {

}
