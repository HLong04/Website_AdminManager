package com.be.api_pilot.mapper;


import com.be.api_pilot.dto.request.CreateAccountRequest;
import com.be.api_pilot.dto.response.AccountResponse;
import com.be.api_pilot.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {
	
	Account toEntity(CreateAccountRequest request);
	
	@Mapping(source = "accountID", target = "accountId")
	AccountResponse toResponse(Account account);
}
