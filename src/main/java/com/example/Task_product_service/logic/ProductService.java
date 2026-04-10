package com.example.Task_product_service.logic;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import com.example.Task_product_service.dto.ProductRequestDTO;
import com.example.Task_product_service.dto.ProductResponseDTO;
import com.example.Task_product_service.entity.Product;
import com.example.Task_product_service.repository.ProductRepository;


@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private ModelMapper modelMapper;

	public ProductResponseDTO createproduct(ProductRequestDTO dto) {

		Product product=modelMapper.map(dto, Product.class);
		product.setCreatedAt(LocalDateTime.now());
		 product.setAvailable(dto.getStock() > 0);

		 product.setImageUrls(dto.getImageUrls());
		Product savedUser=productRepository.save(product);

		return modelMapper.map(savedUser, ProductResponseDTO.class);
	}

	public ProductResponseDTO getProductById(Long id) {

		Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

		return modelMapper.map(product, ProductResponseDTO.class);
	}

	public ProductRequestDTO updateProduct(Long id,ProductRequestDTO dto) {

		Product product=productRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Product not found"));

		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setSku(dto.getSku());
        product.setCategory(dto.getCategory());
        product.setRating(dto.getRating());
        product.setStock(dto.getStock());
        product.setImageUrls(dto.getImageUrls());

        product.setAvailable(dto.getStock() > 0);

        Product updatedProduct=productRepository.save(product);

        return modelMapper.map(updatedProduct, ProductRequestDTO.class);

	}

	public void deleteProduct(Long id) {
		Product product=productRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Product not found"));
		productRepository.delete(product);

	}

	 public Page<ProductResponseDTO> searchProducts(String keyword, int page) {

	        Pageable pageable = PageRequest.of(page, 5);

	        Page<Product> products =
	                productRepository.findByNameContainingIgnoreCase(keyword, pageable);

	        return products.map(product -> modelMapper.map(product, ProductResponseDTO.class));
	    }

}
