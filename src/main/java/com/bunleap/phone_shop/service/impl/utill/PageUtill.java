package com.bunleap.phone_shop.service.impl.utill;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface PageUtill {
	int DEFAUL_PAGE_LIMIT = 2;
	int DEFAUL_PAGE_NUMBER = 1;
	String PAGE_LIMIT = "_limit";
	String PAGE_NUMBER = "_page";

	static Pageable getPageable(int pageNumber, int pageSize) {
		if(pageNumber < DEFAUL_PAGE_NUMBER) {
			pageNumber = DEFAUL_PAGE_NUMBER;
		}
		if(pageSize < 1) {
			pageSize = DEFAUL_PAGE_LIMIT;
		}
		Pageable pageable = PageRequest.of(pageNumber - 1	, pageSize);
		return pageable;
	}
	
}
