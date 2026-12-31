package com.bunleap.phone_shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bunleap.phone_shop.entity.ProductImportHistory;

public interface ProductImportHistoryRepository extends JpaRepository<ProductImportHistory, Long> {

}
