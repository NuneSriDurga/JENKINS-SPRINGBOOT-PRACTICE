package com.klef;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {
	
	@GetMapping("/")
	public String home() {
		return "CI/CD Project";
	}
	@GetMapping("/practice")
	public String practice() {
		return "Jenkins Practice";
	}

}
