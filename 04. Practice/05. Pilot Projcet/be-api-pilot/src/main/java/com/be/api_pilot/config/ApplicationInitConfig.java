package com.be.api_pilot.config;

import com.be.api_pilot.entity.Account;
import com.be.api_pilot.entity.Role;
import com.be.api_pilot.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class ApplicationInitConfig {
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Bean
	ApplicationRunner applicationRunner(AccountRepository accountRepository) {
		return args -> {
			if (accountRepository.findByEmail("admin@admin.com").isEmpty()){
				Account account = Account.builder()
						.email("admin@admin.com")
						.password(passwordEncoder.encode("admin"))
						.accountName("Admin")
						.phone("0987654321")
						.isActive(true)
						.role(Role.ADMIN)
						.address("Hue")
						.build();
				accountRepository.save(account);
			}
		};
	}
}
