package com.bunleap.phone_shop.service.impl;

import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.entity.Color;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.repository.ColorRepository;
import com.bunleap.phone_shop.service.ColorService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ColorServiceImpl implements ColorService{
	private final ColorRepository colorRepository;
	@Override
	public Color create(Color color) {		
		return  colorRepository.save(color);
	}

	@Override
	public Color getById(Long id) {
		return colorRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("color", id));
	}

}
