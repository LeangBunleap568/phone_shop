package com.bunleap.phone_shop.service;

import java.util.List;

import com.bunleap.phone_shop.entity.Model;

public interface ModelService {
	Model save(Model model);
	List<Model> getByBrand(Integer brandId);
}
