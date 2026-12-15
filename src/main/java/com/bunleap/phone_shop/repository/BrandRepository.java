package com.bunleap.phone_shop.repository;

import com.bunleap.phone_shop.entity.Brand; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> {

}
