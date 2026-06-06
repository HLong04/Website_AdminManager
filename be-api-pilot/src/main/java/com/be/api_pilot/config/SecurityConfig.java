package com.be.api_pilot.config;

import com.be.api_pilot.security.CustomJwtDecoder;
import com.be.api_pilot.security.JwtAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	private CustomJwtDecoder customJwtDecoder;

	private final String[] PUBLIC_POST_URLS = {"/api/auth/register", "/api/auth/log-in", "/api/auth/log-out", "/api/auth/refresh", "/api/products/upload", "/api/brands/upload", "/api/products/search"};
<<<<<<< HEAD
	private final String[] PUBLIC_GET_URLS = {"/api/brands/**", "/api/products/**" ,"/api/dashboard/summary", "/api/dashboard/summary-admin"};
=======
	private final String[] PUBLIC_GET_URLS = {"/api/brands/**", "/api/products/**" ,"/api/dashboard/summary"};
>>>>>>> 05b3a758ec56bec24ee82d4dca47dfed220166e9

	@Bean
	public JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
		grantedAuthoritiesConverter.setAuthoritiesClaimName("role");
		grantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");
		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
		converter.setJwtGrantedAuthoritiesConverter(grantedAuthoritiesConverter);
		return converter;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) {
		http
				.cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(
						auth -> auth
								.requestMatchers(HttpMethod.POST, PUBLIC_POST_URLS).permitAll()
								.requestMatchers(HttpMethod.GET, PUBLIC_GET_URLS).permitAll()
								.requestMatchers("/uploads/**").permitAll()
								.anyRequest().authenticated())
				.oauth2ResourceServer(
						oauth2 -> oauth2
								.jwt(
										jwt -> jwt
												.decoder(customJwtDecoder)
												.jwtAuthenticationConverter(jwtAuthenticationConverter()))
								.authenticationEntryPoint(new JwtAuthenticationEntryPoint())
				)
				.csrf(AbstractHttpConfigurer::disable);
		return http.build();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration corsConfiguration = new CorsConfiguration();
		corsConfiguration.addAllowedOrigin("http://localhost:3000");
		corsConfiguration.addAllowedMethod("*");
		corsConfiguration.addAllowedHeader("*");
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", corsConfiguration);
		return source;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}