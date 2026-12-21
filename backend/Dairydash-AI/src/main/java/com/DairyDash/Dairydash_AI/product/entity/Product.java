package com.DairyDash.Dairydash_AI.product.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.persistence.autoconfigure.EntityScan;

import com.DairyDash.Dairydash_AI.category.entity.Category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = " products")
public class Product {
	
			@Id
			@GeneratedValue(strategy = GenerationType.IDENTITY)
			private Long id;
			
			@Column(nullable = false,unique = true,length = 50)
			private String sku;   //stock keeping Unit
			
			@Column(nullable = false,length = 130)
			private String name;
			@Column(length = 500)
			private String description;
			
			@Column(nullable = false,precision = 12,scale = 2 )
			private BigDecimal prize;
			@Column(nullable = false,length = 50)
			private String unit="piece";
			
			@Column(nullable = false)
			private boolean active = true;
			
			@ManyToOne(fetch = FetchType.LAZY,optional = false)
			@JoinColumn(name = "category_id",nullable = false)
			private Category category;
			
			@Column(name = "created_at",insertable = false,updatable = false)
			private LocalDateTime createdAt;

			public Product() {
				super();
			}

			public Long getId() {
				return id;
			}

			public void setId(Long id) {
				this.id = id;
			}

			public String getSku() {
				return sku;
			}

			public void setSku(String sku) {
				this.sku = sku;
			}

			public String getName() {
				return name;
			}

			public void setName(String name) {
				this.name = name;
			}

			public String getDescription() {
				return description;
			}

			public void setDescription(String description) {
				this.description = description;
			}

			public BigDecimal getPrize() {
				return prize;
			}

			public void setPrize(BigDecimal prize) {
				this.prize = prize;
			}

			public String getUnit() {
				return unit;
			}

			public void setUnit(String unit) {
				this.unit = unit;
			}

			public boolean isActive() {
				return active;
			}

			public void setActive(boolean active) {
				this.active = active;
			}

			public Category getCategory() {
				return category;
			}

			public void setCategory(Category category) {
				this.category = category;
			}

			public LocalDateTime getCreatedAt() {
				return createdAt;
			}

			public void setCreatedAt(LocalDateTime createdAt) {
				this.createdAt = createdAt;
			}
			
			
}
