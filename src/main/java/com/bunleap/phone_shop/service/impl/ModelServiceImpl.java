package com.bunleap.phone_shop.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.entity.Model;
import com.bunleap.phone_shop.repository.ModelRepository;
import com.bunleap.phone_shop.service.ModelService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class ModelServiceImpl implements ModelService{
	private final ModelRepository modelRepository;
	@Override
	public Model save(Model model) {
		return modelRepository.save(model);
	}
	@Override
	public List<Model> getByBrand(Long brandId) {
		return modelRepository.findByBrandId(brandId);
	}
	@Override
	public Model getById(Long id) {
		return modelRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Model", id));
	}

}
