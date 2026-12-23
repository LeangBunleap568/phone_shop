package com.bunleap.phone_shop.utill;

import java.util.List;

public class GeneralUtils {
	
	// convert list of string to list of integer
	// ["Dara","Thida","Seyha"]
	// => [4,5,5]
	
	public static List<Integer> toIntegerList(List<String> list){
		return list.stream()
			.map(s -> s.length())
			.toList();
	}
	public static List<Integer> toEvenNumber(List<Integer> list){
		return list.stream().filter(n -> n %2 == 0).toList();
	}
}