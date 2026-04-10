package com.example.Task_product_service.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="product_info")
public class Product {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String description;
	    private Double price;
	    private String sku;

	    private String category;
	    private Double rating;
	    private Integer stock;

	    @ElementCollection
	    private List<String> imageUrls;
	    private Boolean available;

	    private LocalDateTime createdAt;
	}

