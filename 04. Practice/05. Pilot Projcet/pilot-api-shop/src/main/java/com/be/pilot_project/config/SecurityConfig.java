package com.be.pilot_project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.spec.SecretKeySpec;

@Configuration
public class SecurityConfig {
	private final String[] PUBLIC_ENDPOINT =  {""};
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
//		http.authorizeHttpRequests(request -> request.requestMatchers(HttpMethod.POST, "/Customer").permitAll()
//				.anyRequest().authenticated());
		
		http.oauth2ResourceServer(oauth -> oauth.jwt(jwtConfigurer ->
				jwtConfigurer.decoder(jwtDecoder())));
		
		// Tắt tính năng chống giả mạo CSRF (Bắt buộc phải tắt khi làm API)
		// và Cho phép tất cả các request được đi qua mà không cần đăng nhập
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
		return http.build();
	}
	
//	@Bean
//	public AuthenticationManager authenticationManager() throws Exception {}
	
	@Bean
	JwtDecoder jwtDecoder(){
		SecretKeySpec secretKeySpec = new SecretKeySpec("secert".getBytes(), "HS512");
		return NimbusJwtDecoder.withSecretKey(secretKeySpec).macAlgorithm(MacAlgorithm.HS512).build();
	}
}