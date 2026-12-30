package com.bunleap.phone_shop.service;

import com.bunleap.phone_shop.entity.ProductEntity;

public interface ProductService {
	ProductEntity create(ProductEntity product);
	ProductEntity getById(Long id);
}
