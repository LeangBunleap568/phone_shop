package com.bunleap.phone_shop.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.bunleap.phone_shop.entity.BrandEntity;

public interface BrandService {
	
	BrandEntity create (BrandEntity brand);
	BrandEntity getById(Long id);
	BrandEntity update (Long id,BrandEntity brand);
	List<BrandEntity> getBrands();
	List<BrandEntity> getBrands(String name);
//	List<Brand> getBrands(Map<String, String> params);
	Page<BrandEntity> getBrands(Map<String, String> params);
}
