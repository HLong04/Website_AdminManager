package com.be.api_pilot.repository;

import com.be.api_pilot.entity.Account;
import com.be.api_pilot.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
	Boolean existsByEmail(String email);
	
	Optional<Account> findByEmail(String email);
}