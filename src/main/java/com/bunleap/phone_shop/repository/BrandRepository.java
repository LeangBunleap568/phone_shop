package com.bunleap.phone_shop.repository;

import com.bunleap.phone_shop.entity.Brand;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> , JpaSpecificationExecutor<Brand> {
	List <Brand> findByNameContainingIgnoreCase(String name);
}
 