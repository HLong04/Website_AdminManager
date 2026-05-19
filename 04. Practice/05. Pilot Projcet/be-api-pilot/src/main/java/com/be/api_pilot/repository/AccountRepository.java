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
	
	@Query("SELECT a FROM Account a WHERE a.role = 1")
	Page<Account> getAllByUser(Pageable pageable);
	
	Boolean existsByEmail(String email);
	
	Optional<Account> findByEmail(String email);
	
	@Query("SELECT a FROM Account a WHERE " +
		   "(:keyword IS NULL OR a.accountName LIKE %:keyword%) OR " +
		   "(:keyword IS NULL OR a.email LIKE %:keyword%) OR " +
		   "(:keyword IS NULL OR a.phone LIKE %:keyword%)")
	Page<Account> search(@Param("keyword") String keyword,
						 Pageable pageable);
	
	Long countAccountByRole(Role role);
}