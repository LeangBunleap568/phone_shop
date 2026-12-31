package com.bunleap.phone_shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.bunleap.phone_shop.dto.ProductDTO;
import com.bunleap.phone_shop.dto.ProductImportDTO;
import com.bunleap.phone_shop.entity.Product;
import com.bunleap.phone_shop.entity.ProductImportHistory;
import com.bunleap.phone_shop.service.ColorService;
import com.bunleap.phone_shop.service.ModelService;

@Mapper(componentModel = "spring" , uses = {ModelService.class,ColorService.class})
public interface ProductMapper {
	@Mapping(target = "model" , source="modelId")
	@Mapping(target = "color" , source="colorId")
	Product toProduct(ProductDTO dto);
	@Mapping(target = "product",source = "product")
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "dateImport", ignore = true)
	ProductImportHistory toProductImportHistory(ProductImportDTO dto,Product product);
}
