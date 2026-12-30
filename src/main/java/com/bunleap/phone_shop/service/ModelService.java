package com.bunleap.phone_shop.service;

import java.util.List;

import com.bunleap.phone_shop.entity.ModelEntity;

public interface ModelService {
	ModelEntity save(ModelEntity model);
	List<ModelEntity> getByBrand(Long brandId);
	ModelEntity getById(Long id);      
}
