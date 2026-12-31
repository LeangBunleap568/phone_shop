package com.bunleap.phone_shop.dto;

import java.math.BigDecimal;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import lombok.Data;
@Data
public class ProductImportDTO {
	@NotNull(message = "Product id can't be null")
	private Long productId;
	@NotNull(message = "Import unit can't be null")
	@Min(value = 1, message = "import unit must be greater than 0")
	private Integer importUnit;
	@NotNull(message = "Price can't be null")
	@DecimalMin(value = "0.000001", message = "Price must be greater than 0")
	private BigDecimal pricePerUnit;

	// To DO
//	@NotNull(message = "Import date can't be null")
//	private LocalDate dateImport;
}
