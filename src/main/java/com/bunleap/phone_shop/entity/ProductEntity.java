package com.bunleap.phone_shop.entity;



import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;


import lombok.Data;
@Data
@Entity
@Table(name = "products",uniqueConstraints = {@UniqueConstraint(columnNames = {"model_id","color_id"})})
public class ProductEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(name = "name",unique = true)
	private String name;
	@Column(name = "image_path")
	private String imagePath;

	@Column(name = "available_unit")
	private Integer availableUnit;

	@ManyToOne
	@JoinColumn(name = "model_id")
	private ModelEntity model;
	
	@ManyToOne
	@JoinColumn(name = "color_id")
	private ColorEntity color;
	
	@Column(name = "sale_price")
	private BigDecimal salePrice;
}
