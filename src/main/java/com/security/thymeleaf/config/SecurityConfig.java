package com.security.thymeleaf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	// Users define 
	@Bean
	public UserDetailsService userDetailsService() {
		InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

		manager.createUser(User.withUsername("rajesh").password("{noop}12345") // {noop} uses plain password
				.roles("USER").build());

		manager.createUser(User.withUsername("admin").password("{noop}admin123").roles("ADMIN").build());

		return manager;
	}

	// Security rules
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/home").permitAll().requestMatchers("/user")
				.hasRole("USER").requestMatchers("/admin").hasRole("ADMIN").anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login") // custom login page
						.permitAll())
				.logout(logout -> logout.permitAll());

		return http.build();
	}
}
