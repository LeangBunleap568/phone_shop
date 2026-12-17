package com.bunleap.phone_shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.bunleap.phone_shop.entity.Brand;
import com.bunleap.phone_shop.dto.BrandDTO;
import com.bunleap.phone_shop.service.BrandService;
import com.bunleap.phone_shop.util.Mapper;

import lombok.Getter;

@RestController
@RequestMapping("brands")
public class BrandController {
	@Autowired
	private BrandService brandService;
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
		Brand brand = Mapper.toBrand(brandDTO);
		brand = brandService.create(brand);
		return ResponseEntity.ok(Mapper.toBrandDTO(brand));
	}
	@GetMapping("{id}")
	public ResponseEntity<?> getOneBrand(@PathVariable("id") Integer BrandId){
		Brand brand = brandService.getById(BrandId);
		return ResponseEntity.ok(Mapper.toBrandDTO(brand));
	}
	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable("id") Integer BrandId , @RequestBody BrandDTO brandDTO){
		// BrandDTO ──toBrand()──►    Brand (ពី Client → ទៅ Database)
		// វាជាកន្លែងដែលការចម្ងង new name ពី clientទៅក្នុង object Brand ថ្មីមួយ
		Brand brand = Mapper.toBrand(brandDTO);
		// ​ប្រគល់ការងារឪ្យ Service
		Brand updatedBrand = brandService.update(BrandId, brand);
		// respon
		return ResponseEntity.ok(Mapper.toBrandDTO(updatedBrand)) ;
	}
}
