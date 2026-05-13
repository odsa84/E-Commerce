package com.gapsi.product.controller;

import com.gapsi.product.dto.ProductResponse;
import com.gapsi.product.mapper.ProductMapper;
import com.gapsi.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	private final ProductService productService;
	private final ProductMapper productMapper;

	public ProductController(final ProductService productService, final ProductMapper productMapper) {
		this.productService = productService;
		this.productMapper = productMapper;
	}

	@GetMapping("/search")
	public ResponseEntity<List<ProductResponse>> search(@RequestParam final String query) {
		List<ProductResponse> response = productService.search(query).stream()
			.map(productMapper::entityToDto)
			.toList();

		return ResponseEntity.ok(response);
	}
}
