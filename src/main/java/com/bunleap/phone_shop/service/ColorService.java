package com.bunleap.phone_shop.service;

import com.bunleap.phone_shop.entity.Color;

public interface ColorService {
	Color create(Color color);
	Color getById(Long id);
}
