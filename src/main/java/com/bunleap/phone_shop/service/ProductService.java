package com.bunleap.phone_shop.service;

import com.bunleap.phone_shop.dto.ProductImportDTO;
import com.bunleap.phone_shop.entity.Product;

public interface ProductService {
	Product create(Product product);
	Product getById(Long id);
	void importProduct(ProductImportDTO productImportDTO);
}
