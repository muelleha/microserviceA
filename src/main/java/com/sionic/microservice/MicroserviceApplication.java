package com.sionic.microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceApplication.class, args);
	}

	// Der neue Add-Endpoint
	@GetMapping("/")
	public String dummy() { return "I' m here"; };

	@GetMapping("/add")
	public int add(@RequestParam("zahl1") int zahl1, @RequestParam("zahl2") int zahl2)
	{
		return zahl1 + zahl2;
	}
}
