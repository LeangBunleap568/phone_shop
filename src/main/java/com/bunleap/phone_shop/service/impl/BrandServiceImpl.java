package com.bunleap.phone_shop.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.bunleap.phone_shop.entity.BrandEntity;
import com.bunleap.phone_shop.exception.ApiException;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.repository.BrandRepository;
import com.bunleap.phone_shop.service.BrandService;
import com.bunleap.phone_shop.service.impl.utill.PageUtill;
import com.bunleap.phone_shop.specification.BrandFilter;
import com.bunleap.phone_shop.specification.BrandSpec;
import com.bunleap.phone_shop.utill.BrandFields;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
	@Autowired
	private final BrandRepository brandRepository;

	@Override
	public BrandEntity create(BrandEntity brand) {
		return brandRepository.save(brand);
	}

	@Override
	public BrandEntity getById(Long id) {
		return brandRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Brand", id));
	}

	@Override
	public BrandEntity update(Long id, BrandEntity brandUpdate) {
		BrandEntity brand = getById(id);
		// ទាញ name ថ្មីមកដាក់ពីលើnameចាស់់
		brand.setName(brandUpdate.getName());
		return brandRepository.save(brand);
	}

	@Override
	public List<BrandEntity> getBrands() {
		return brandRepository.findAll();
	}

	@Override
	public List<BrandEntity> getBrands(String name) {
		return brandRepository.findByNameContainingIgnoreCase(name);
	}
//	@Override
//	public List<Brand> getBrands(Map<String, String> params) {
//	    // ① Filter
//	    BrandFilter brandFilter = new BrandFilter();
//
//	    if (params.containsKey(BrandFields.NAME)) {
//	        String name = params.get(BrandFields.NAME);
//	        brandFilter.setName(name);
//	    }
//
//	    if (params.containsKey(BrandFields.ID)) {
//	        String id = params.get(BrandFields.ID);
//	        brandFilter.setId(Integer.parseInt(id));
//	    }
//
//	    // ② Query (គ្មាន Pageable)
//	    BrandSpec brandSpec = new BrandSpec(brandFilter);
//	    return brandRepository.findAll(brandSpec);      // → List<Brand>
//	}
	@Override
	public Page<BrandEntity> getBrands(Map<String, String> params) {
		// check fillter
		BrandFilter brandFilter = new BrandFilter();
		if (params.containsKey(BrandFields.NAME)) {
			String name = params.get(BrandFields.NAME);
			brandFilter.setName(name);
		}
		if (params.containsKey(BrandFields.ID)) {
			String id = params.get(BrandFields.ID);
			brandFilter.setId(Long.parseLong(id));
		}
		// check pagination
		int pageLimit = PageUtill.DEFAUL_PAGE_LIMIT;
		if (params.containsKey(PageUtill.PAGE_LIMIT)) {
			pageLimit = Integer.parseInt(params.get(PageUtill.PAGE_LIMIT));
		}
		int pageNumber = PageUtill.DEFAUL_PAGE_NUMBER;
		if (params.containsKey(PageUtill.PAGE_NUMBER)) {
			pageNumber = Integer.parseInt(params.get(PageUtill.PAGE_NUMBER));
		}
		BrandSpec brandSpec = new BrandSpec(brandFilter);
		Pageable pageable = PageUtill.getPageable(pageNumber, pageLimit);
		Page<BrandEntity> page = brandRepository.findAll(brandSpec, pageable);
		return page;
	}

}
