package com.bunleap.phone_shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

// map struct loombok dependency
import com.bunleap.phone_shop.dto.BrandDTO;
import com.bunleap.phone_shop.entity.BrandEntity;
@Mapper
public interface BrandMapper {
	BrandMapper INSTANCE = 	Mappers.getMapper(BrandMapper.class);
	BrandEntity toBrand(BrandDTO brandDTO);
	BrandDTO toBrandDTO(BrandEntity entity);
}
