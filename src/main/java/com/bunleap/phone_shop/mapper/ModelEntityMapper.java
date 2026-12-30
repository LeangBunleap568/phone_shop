package com.bunleap.phone_shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.bunleap.phone_shop.dto.ModelDTO;
import com.bunleap.phone_shop.entity.ModelEntity;
import com.bunleap.phone_shop.service.BrandService;

@Mapper(componentModel = "spring", uses = {BrandService.class})
public interface ModelEntityMapper {
	ModelEntityMapper INSTANCE = Mappers.getMapper(ModelEntityMapper.class);
	@Mapping(target = "brand",source="brandId")
	ModelEntity toModel(ModelDTO dto);
	@Mapping(target = "brandId",source="brand.id")
	ModelDTO toModelDTO(ModelEntity model);
}
