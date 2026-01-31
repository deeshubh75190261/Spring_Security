package com.springSecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class MySecurityConfig extends WebSecurityConfigurerAdapter {

	@Override
	protected void configure(HttpSecurity http) throws Exception {

		http.authorizeRequests()
//		.antMatchers("/home","login","/register")
				.antMatchers("/public/**").permitAll()
//		.hasRole("NORMAL")
				.anyRequest().authenticated().and().httpBasic();
	}

//	Role - High level overview -> NORMAL : READ === ADMIN : READ, WRIte, UPDATE
//	Authority - permission -> READ WRITE

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {

		auth.inMemoryAuthentication().withUser("Deepak").password(this.passwordEncoder().encode("22222"))
				.roles("NORMAL");
		auth.inMemoryAuthentication().withUser("Patil").password(this.passwordEncoder().encode("11111")).roles("ADMIN");

	}

	@Bean
	public PasswordEncoder passwordEncoder() {

		return new BCryptPasswordEncoder(10);
	}

}
