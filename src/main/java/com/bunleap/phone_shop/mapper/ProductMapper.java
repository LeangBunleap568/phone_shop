package com.bunleap.phone_shop.mapper;

import java.lang.annotation.Target;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.bunleap.phone_shop.dto.ProductDTO;
import com.bunleap.phone_shop.entity.ProductEntity;
import com.bunleap.phone_shop.service.ColorService;
import com.bunleap.phone_shop.service.ModelService;

@Mapper(componentModel = "spring" , uses = {ModelService.class,ColorService.class})
public interface ProductMapper {
	@Mapping(target = "model" , source="modelId")
	@Mapping(target = "color" , source="colorId")
	ProductEntity toProductEntity(ProductDTO dto);
}
