package com.be.pilot_project.mapper;

import com.be.pilot_project.dto.BrandDTO;
import com.be.pilot_project.entity.Brand;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface BrandMapper extends BaseMapper<Brand, BrandDTO> {
}
