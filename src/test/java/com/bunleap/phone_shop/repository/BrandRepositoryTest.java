package com.bunleap.phone_shop.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.bunleap.phone_shop.entity.Brand;
import com.bunleap.phone_shop.service.BrandService;
@DataJpaTest
public class BrandRepositoryTest {
	
	@Autowired
	private BrandRepository brandRepository;
	//given
	@Test
	public void BrandRepTest() {
		Brand brand = new Brand();
		brand.setName("leap");
		brandRepository.save(brand);
	// given
	List<Brand>  brandName = brandRepository.findByNameContainingIgnoreCase("L");
	assertEquals("leap",brandName.get(0).getName() );
	}
	
		
	
}
