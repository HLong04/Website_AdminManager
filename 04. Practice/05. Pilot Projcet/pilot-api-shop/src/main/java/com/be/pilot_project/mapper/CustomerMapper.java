package com.be.pilot_project.mapper;

import com.be.pilot_project.dto.CustomerDTO;
import com.be.pilot_project.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper extends BaseMapper<Customer, CustomerDTO> {
	
	@Override
	@Mapping(source = "province.provinceName", target = "provinceName")
	CustomerDTO toDto(Customer entity);
	
	@Override
	@Mapping(source = "password", target = "password")
	Customer toEntity(CustomerDTO dto);
}
