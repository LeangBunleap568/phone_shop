package com.bunleap.phone_shop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bunleap.phone_shop.entity.ModelEntity;

public interface ModelRepository extends JpaRepository<ModelEntity, Long>{
	List<ModelEntity> findByBrandId(Long brandId);
}
