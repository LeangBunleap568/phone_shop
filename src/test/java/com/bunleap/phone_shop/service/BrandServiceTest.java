package com.bunleap.phone_shop.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.verification.Times;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bunleap.phone_shop.entity.BrandEntity;
import com.bunleap.phone_shop.exception.ResourceNotFoundException;
import com.bunleap.phone_shop.repository.BrandRepository;
import com.bunleap.phone_shop.service.impl.BrandServiceImpl;

@ExtendWith(MockitoExtension.class)
public class BrandServiceTest {
	@Mock
	private BrandRepository brandRepository;
	private BrandService brandService;
	@BeforeEach
	public void setup () {
		brandService = new BrandServiceImpl(brandRepository);
	}
	@Test
	public void TestCreate () {
		/* // given
		Brand brand = new Brand();
		brand.setName("Samsung");
		brand.setId(1L);
		// when
		when(brandRepository.save(any(Brand.class))).thenReturn(brand);
		Brand input = brandService.create(new Brand());
		// than
		assertEquals("Samsung",input.getName());
		*/
		
		// give 
		BrandEntity brand = new BrandEntity();
		brand.setName("Samsung");
		brand.setId(1L);
		// when
		brandService.create(brand);
		// than
		verify(brandRepository,times(1)).save(brand);
	}
	@Test
	public void getId_Success() {
		// given
		BrandEntity brand = new BrandEntity();
		brand.setName("Samsung");
		brand.setId(1L);
		//when 
		when(brandRepository.findById(1L)).thenReturn(Optional.of(brand));
		BrandEntity input = brandService.getById(1L);
		// then
		assertEquals(1,input.getId() );
	}
	@Test
	public void getId_Throw() {
		// given
		
		//when
			when(brandRepository.findById(2L)).thenReturn(Optional.empty());
			assertThatThrownBy(()-> brandService.getById(2L))
				.isInstanceOf(ResourceNotFoundException.class)
				.hasMessage("Brand with id = 2 not found");
		//than
	}
}
