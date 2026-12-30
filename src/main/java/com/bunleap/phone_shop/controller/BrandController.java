package com.bunleap.phone_shop.controller;

import com.bunleap.phone_shop.repository.BrandRepository;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bunleap.phone_shop.entity.BrandEntity;
import com.bunleap.phone_shop.entity.ModelEntity;
import com.bunleap.phone_shop.mapper.BrandMapper;
import com.bunleap.phone_shop.mapper.ModelEntityMapper;
import com.bunleap.phone_shop.dto.BrandDTO;
import com.bunleap.phone_shop.dto.ModelDTO;
import com.bunleap.phone_shop.dto.PageDTO;
import com.bunleap.phone_shop.dto.PaginationDTO;
import com.bunleap.phone_shop.service.BrandService;
import com.bunleap.phone_shop.service.ModelService;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import springfox.documentation.swagger2.mappers.ModelMapper;
@RequiredArgsConstructor
@RestController
@RequestMapping("brands")
public class BrandController {
	private final BrandRepository brandRepository;
	private final BrandService brandService;
	private final ModelEntityMapper modelMapper;
	private final ModelService modelService;
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
		BrandEntity brand = BrandMapper.INSTANCE.toBrand(brandDTO);
		brand = brandService.create(brand);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
	}

	@GetMapping("{id}")
	public ResponseEntity<?> getOneBrand(@PathVariable("id") Long BrandId) {
		BrandEntity brand = brandService.getById(BrandId);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
	}

	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable("id") Long BrandId, @RequestBody BrandDTO brandDTO) {
		// BrandDTO ──toBrand()──► Brand (ពី Client → ទៅ Database)
		// វាជាកន្លែងដែលការចម្ងង new name ពី clientទៅក្នុង object Brand ថ្មីមួយ
		BrandEntity brand = BrandMapper.INSTANCE.toBrand(brandDTO);
		// ​ប្រគល់ការងារឪ្យ Service
		BrandEntity updatedBrand = brandService.update(BrandId, brand);
		// respon
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(updatedBrand));
	}

	@GetMapping()
	public ResponseEntity<?> getBrands	(@RequestParam Map<String, String> params) {
		Page<BrandEntity> page = brandService.getBrands(params);
		PageDTO pagedto = new PageDTO(page);
//		List<BrandDTO> list = brandService.getBrands(params)
//				.stream()
//				.map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
//				.collect(Collectors.toList());
		return ResponseEntity.ok(pagedto);
	}
	@GetMapping("{id}/models")
	public ResponseEntity<?> getModelByBrandId(@PathVariable("id") Long brandId) {
		List<ModelEntity> models = modelService.getByBrand(brandId);
		List<ModelDTO> list = models.stream()
				.map(modelMapper::toModelDTO)
				.toList();
		return ResponseEntity.ok(list);
	}

}
