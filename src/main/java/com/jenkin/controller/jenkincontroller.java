package com.jenkin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class jenkincontroller {
	@GetMapping(value="/get")
	public String hello() {
		return "Hello World";
				
	}
}
