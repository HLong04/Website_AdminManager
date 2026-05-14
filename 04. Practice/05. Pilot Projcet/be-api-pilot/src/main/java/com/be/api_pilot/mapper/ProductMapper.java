package com.be.api_pilot.mapper;

import com.be.api_pilot.dto.request.CreateProductRequest;
import com.be.api_pilot.dto.response.ProductResponse;
import com.be.api_pilot.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
	ProductEntity toEntity(CreateProductRequest request);
	@Mapping(source = "productID", target = "productId")
	ProductResponse toResponse(ProductEntity productEntity);
}
