package com.example.Task_product_service.dto;

import lombok.Data;

@Data
public class ProductResponseDTO {

	private String name;
	private String description;
	private Double price;
	private Boolean available;
	private String category;
}
