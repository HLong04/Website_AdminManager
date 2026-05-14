package com.be.api_pilot.mapper;

import com.be.api_pilot.dto.request.CreateBrandRequest;
import com.be.api_pilot.dto.response.BrandResponse;
import com.be.api_pilot.entity.BrandEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "Spring")
public interface BrandMapper {
	BrandEntity toEntity(CreateBrandRequest request);
	
	@Mapping(source = "brandID", target = "brandId")
	BrandResponse toResponse(BrandEntity brand);
}
