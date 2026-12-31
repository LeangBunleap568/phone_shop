package com.bunleap.phone_shop.service.impl;

import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.dto.ProductImportDTO;
import com.bunleap.phone_shop.entity.Product;
import com.bunleap.phone_shop.entity.ProductImportHistory;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.mapper.ProductMapper;
import com.bunleap.phone_shop.repository.ProductImportHistoryRepository;
import com.bunleap.phone_shop.repository.ProductRespository;
import com.bunleap.phone_shop.service.ProductService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
	private final ProductRespository productRespository;
	private final ProductImportHistoryRepository importHistoryRepository;
	private final ProductMapper productMapper;
	@Override
	public Product create(Product product) {
		String name  = "%s %s"
				.formatted(product.getModel().getName(),product.getColor().getName());
		product.setName(name);
		return productRespository.save(product);
	}

	@Override
	public Product getById(Long id) {
		return productRespository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("product", id));
	}

	@Override
	public void importProduct(ProductImportDTO productImportDTO) {
		// update and sum available
		Product product = getById(productImportDTO.getProductId());
		// prodect NullPointerException
		Integer avalableUnit = 0;
		// avalable = user input
		// first = AvailableUnit = null
		if(product.getAvailableUnit() != null) {
			avalableUnit = product.getAvailableUnit();
		}
		product.setAvailableUnit(avalableUnit + productImportDTO.getImportUnit());
		productRespository.save(product);

		// save product import history
		ProductImportHistory importHistory = productMapper.toProductImportHistory(productImportDTO, product);
		importHistoryRepository.save(importHistory);
	}

}
