package com.security.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/home")
	public String home() {
		return "home"; // home.html
	}

	@GetMapping("/user")
	public String user() {
		return "user"; // user.html
	}

	@GetMapping("/admin")
	public String admin() {
		return "admin"; // admin.html
	}

	@GetMapping("/login")
	public String login() {
		return "login"; // login.html
	}
}
