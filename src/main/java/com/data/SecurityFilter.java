package com.data;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.beans.factory.annotation.Value;
import java.util.List;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SecurityFilter {


	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf().disable().cors().and()
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/trustee/save").permitAll()
						.requestMatchers("/trustee/getall").permitAll()
						.requestMatchers("/trustee/saveall").permitAll()
						.requestMatchers("/trustee/delete/{id}").permitAll()
						.requestMatchers("/trustee/update/{id}").permitAll()
						.requestMatchers("/dailyshedule/save").permitAll()
						.requestMatchers("/dailyshedule/saveall").permitAll()
						.requestMatchers("/dailyshedule/getall").permitAll()
						.requestMatchers("/dailyshedule/delete/{id}").permitAll()
						.requestMatchers("/dailyshedule/update/{id}").permitAll()
						.requestMatchers("/festivalshedule/save").permitAll()
						.requestMatchers("/festivalshedule/saveall").permitAll()
						.requestMatchers("/festivalshedule/getall").permitAll()
						.requestMatchers("/festivalshedule/delete/{id}").permitAll()
						.requestMatchers("/festivalshedule/update/{id}").permitAll()
						.requestMatchers("/upcoming/save").permitAll()
						.requestMatchers("/upcoming/saveall").permitAll()
						.requestMatchers("/upcoming/getall").permitAll()
						.requestMatchers("/upcoming/delete/{id}").permitAll()
						.requestMatchers("/upcoming/update/{id}").permitAll()
						.requestMatchers("/eseva/save").permitAll()
						.requestMatchers("/eseva/saveall").permitAll()
						.requestMatchers("/eseva/getall").permitAll()
						.requestMatchers("/eseva/update/{id}").permitAll()
						.requestMatchers("/eseva/delete/{id}").permitAll()
						.requestMatchers("/bappahistory/save").permitAll()
						.requestMatchers("/bappahistory/saveall").permitAll()
						.requestMatchers("/bappahistory/getall").permitAll()
						.requestMatchers("/devloper/save").permitAll()
						.requestMatchers("/devloper/getdevloper").permitAll()
						.requestMatchers("/contact/save").permitAll()
						.requestMatchers("/contact/getall").permitAll()
						.requestMatchers("/user/login").permitAll()
						.requestMatchers("/user/register").permitAll()
						.requestMatchers("/gallery/upload").permitAll()
						.requestMatchers("/gallery/all").permitAll()
						
						.anyRequest().authenticated())
				.formLogin().disable().logout().disable();
		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource(@Value("http://localhost:3001") String frontendUrl) {
		CorsConfiguration config = new CorsConfiguration();
		config.setAllowedOrigins(List.of(frontendUrl));
		config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		config.setAllowedHeaders(List.of("*"));
		config.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);
		return source;
	}

}
