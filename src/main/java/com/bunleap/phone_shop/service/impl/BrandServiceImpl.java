package com.bunleap.phone_shop.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.entity.Brand;
import com.bunleap.phone_shop.repository.BrandRepository;
import com.bunleap.phone_shop.service.BrandService;
@Service
public class BrandServiceImpl implements BrandService{
	@Autowired
	private BrandRepository brandRepository;
	@Override
	public Brand create(Brand brand) {
		return brandRepository.save(brand);
	}

}
