package com.bunleap.phone_shop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bunleap.phone_shop.dto.ProductDTO;
import com.bunleap.phone_shop.entity.ProductEntity;
import com.bunleap.phone_shop.mapper.ProductMapper;
import com.bunleap.phone_shop.service.ProductService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("product")
public class ProductController {
	private final ProductService productService;
	private final ProductMapper productMapper;
	@PostMapping
	public ResponseEntity<?> create (@RequestBody ProductDTO productDTO){
		ProductEntity product = productMapper.toProductEntity(productDTO);
		product = productService.create(product);
		return ResponseEntity.ok(product);
	}
	
}
