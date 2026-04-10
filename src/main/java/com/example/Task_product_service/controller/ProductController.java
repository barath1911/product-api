package com.example.Task_product_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_product_service.dto.ProductRequestDTO;
import com.example.Task_product_service.dto.ProductResponseDTO;
import com.example.Task_product_service.logic.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService  productService;

	@PostMapping
	public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO dto) {
		 ProductResponseDTO response = productService.createproduct(dto);
		 return new ResponseEntity<>(response, HttpStatus.CREATED);
	}


	@GetMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Long id){
		 return ResponseEntity.ok(productService.getProductById(id));
	}


	@PutMapping("/{id}")
	public ResponseEntity<ProductRequestDTO> updateProduct(@PathVariable Long id,@Valid @RequestBody ProductRequestDTO dto){

		return ResponseEntity.ok(productService.updateProduct(id, dto));
	}

	 @DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id){
		 productService.deleteProduct(id);
		 return ResponseEntity.ok("Product deleted successfully");
	}

	 @GetMapping("/search")
	public ResponseEntity<Page<ProductResponseDTO>> searchProducts(
		    @RequestParam String keyword,
		    @RequestParam(defaultValue = "0") int page){

		return ResponseEntity.ok(productService.searchProducts(keyword, page));
	}

}
