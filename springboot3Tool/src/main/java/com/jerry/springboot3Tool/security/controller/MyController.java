package com.jerry.springboot3Tool.security.controller;

import java.util.Collection;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class MyController {
	
	@GetMapping("/hello")
	public String hello(Authentication authentication) {
		//取得使用者的帳號
		String name = authentication.getName();
		//取得使用者權限
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		log.info("authorities: " + authorities);
		return " Hello " + name + " ! " + " 權限 : " + authorities;
	}
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome";
	}
	
}
