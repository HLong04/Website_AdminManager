package com.be.pilot_project.mapper;

import com.be.pilot_project.dto.OrderDTO;
import com.be.pilot_project.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {OrderDetailMapper.class})
public interface OrderMapper {
	@Mapping(source = "customer.customerId", target = "customerId")
	@Mapping(source = "branch.branchId", target = "branchId")
	@Mapping(source = "orderStatus.statusId", target = "statusId")
	@Mapping(source = "voucher.voucherId", target = "voucherId")
	OrderDTO toDto(Order entity);
	
	@Mapping(source = "customerId", target = "customer.customerId")
	@Mapping(source = "branchId", target = "branch.branchId")
	@Mapping(source = "statusId", target = "orderStatus.statusId")
	@Mapping(source = "voucherId", target = "voucher.voucherId")
	Order toEntity(OrderDTO dto);
}
