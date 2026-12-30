package com.bunleap.phone_shop.service.impl;

import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.entity.ModelEntity;
import com.bunleap.phone_shop.entity.ProductEntity;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.repository.ProductRespository;
import com.bunleap.phone_shop.service.ProductService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
	private final ProductRespository productRespository;
	@Override
	public ProductEntity create(ProductEntity product) {
		String name  = "%s %s"
				.formatted(product.getModel().getName(),product.getColor().getName());
		product.setName(name);
		return productRespository.save(product);
	}

	@Override
	public ProductEntity getById(Long id) {
		return productRespository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("product", id));
	}

}
