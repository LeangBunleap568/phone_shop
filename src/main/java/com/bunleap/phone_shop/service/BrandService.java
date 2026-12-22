package com.bunleap.phone_shop.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.bunleap.phone_shop.entity.Brand;

public interface BrandService {
	
	Brand create (Brand brand);
	Brand getById(Integer id);
	Brand update (Integer id,Brand brand);
	List<Brand> getBrands();
	List<Brand> getBrands(String name);
//	List<Brand> getBrands(Map<String, String> params);
	Page<Brand> getBrands(Map<String, String> params);
}
