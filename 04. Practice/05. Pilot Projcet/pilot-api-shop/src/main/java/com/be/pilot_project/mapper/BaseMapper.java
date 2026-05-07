package com.be.pilot_project.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

public interface BaseMapper<E, D> {
	D toDto(E entity);
	
	E toEntity(D dto);
	
	//Dùng để cập nhât dữ liệu k bị null lấy dữ liệu cũ thay vào
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void updateEntity(D dto, @MappingTarget E entity);
}
