package com.bunleap.phone_shop.service;

import com.bunleap.phone_shop.entity.ColorEntity;

public interface ColorService {
	ColorEntity create(ColorEntity color);
	ColorEntity getById(Long id);
}
