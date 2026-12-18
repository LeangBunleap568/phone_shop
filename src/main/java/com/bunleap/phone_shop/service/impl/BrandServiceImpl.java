package com.bunleap.phone_shop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.entity.Brand;
import com.bunleap.phone_shop.exception.ApiException;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.repository.BrandRepository;
import com.bunleap.phone_shop.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService {
	@Autowired
	private BrandRepository brandRepository;

	@Override
	public Brand create(Brand brand) {
		return brandRepository.save(brand);
	}

	@Override
	public Brand getById(Integer id) {
	    return brandRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Brand", id));
	}

	@Override
	public Brand update(Integer id, Brand brandUpdate) {
		Brand brand = getById(id);
		// ទាញ name ថ្មីមកដាក់ពីលើnameចាស់់
		brand.setName(brandUpdate.getName());
		return brandRepository.save(brand);
	}

	@Override
	public List<Brand> getBrands() {
		return brandRepository.findAll();
	}

	@Override
	public List<Brand> getBrands(String name) {
		return brandRepository.findByNameContainingIgnoreCase(name);
	}

}
