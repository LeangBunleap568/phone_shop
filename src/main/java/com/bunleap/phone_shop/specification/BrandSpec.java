package com.bunleap.phone_shop.specification;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.data.jpa.domain.Specification;

import com.bunleap.phone_shop.entity.BrandEntity;
import com.bunleap.phone_shop.utill.BrandFields;

import lombok.Data;

@Data
public class BrandSpec implements Specification<BrandEntity> {
	private final BrandFilter brandFilter;
	// ប្រើវាព្រោះយើងមិនដឺងមិនងាUserនឹងបោះអ្វីមកនឺងទុកលក្ខខណ្ឌបណ្តោះអាសន្ន
	List<Predicate> predicate = new ArrayList<>();
	@Override
	public Predicate toPredicate(Root<BrandEntity> brand, CriteriaQuery<?> query, CriteriaBuilder cb) {
		if (brandFilter.getName() != null) {
			Predicate name = cb.like(cb.upper(brand.get(BrandFields.NAME)),
					"%" + brandFilter.getName().toUpperCase() + "%");
			predicate.add(name);
		}
		if (brandFilter.getId() != null) {
			Predicate id = brand.get(BrandFields.ID).in(brandFilter.getId());
			predicate.add(id);
		}
		return cb.and(predicate.toArray(Predicate[]::new));
	}

}
