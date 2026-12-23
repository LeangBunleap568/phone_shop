package com.bunleap.phone_shop.utill;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class GeneralUtilsTest {

//	@Test
//	public void testToIntegerList() {
		//Given
//		List<String> names = List.of("Dara","Cheata","Thida");
//		//When
//		List<Integer> list = GeneralUtils.toIntegerList(names);
		//Then
		//[4,6,5]
		
//		assertEquals(3, list.size());
//		assertEquals(4, list.get(0));
//		assertEquals(6, list.get(1));
//		assertEquals(5, list.get(2));
//	}
	@Test
	public void TestToEvenNumber() {
		// given
		List<Integer> even = List.of(2,6,7,8,6,4,3,1,1);
		// when 
		List<Integer> evenNumber = GeneralUtils.toEvenNumber(even);
		// Then
		assertEquals(5, evenNumber.size());
	}
	
}