package com.bunleap.phone_shop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bunleap.phone_shop.dto.ModelDTO;
import com.bunleap.phone_shop.entity.ModelEntity;
import com.bunleap.phone_shop.mapper.ModelEntityMapper;
import com.bunleap.phone_shop.service.BrandService;
import com.bunleap.phone_shop.service.ModelService;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping("/models")
public class ModelController {
	private final ModelService modelService;
	private final ModelEntityMapper modelMapper;
	@PostMapping
	public ResponseEntity<?> create (@RequestBody ModelDTO modelDTO){
		ModelEntity model = modelMapper.toModel(modelDTO);
		model = modelService.save(model);
		return ResponseEntity.ok(modelMapper.toModelDTO(model));
	}
}
