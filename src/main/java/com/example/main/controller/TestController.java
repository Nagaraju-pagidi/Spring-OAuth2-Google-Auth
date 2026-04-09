package com.example.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	
	
	@GetMapping("/public")
	public String getpublic() {
		return " public api called";
	}
	
	@GetMapping("/private-api")
	public String getPrivate() {
		return "private api came through google";
	}
	
	@GetMapping("/private-user")
	public String getPrivateUser(@AuthenticationPrincipal OAuth2User auth2User) {
		return "welcome " + auth2User.getAttribute("name") + " to our app, with email : " + auth2User.getAttribute("email") ;
	}

}
