package com.bunleap.phone_shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bunleap.phone_shop.entity.Product;

public interface ProductRespository extends JpaRepository<Product, Long> {

}
