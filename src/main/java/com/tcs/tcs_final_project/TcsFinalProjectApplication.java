package com.tcs.tcs_final_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class TcsFinalProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(TcsFinalProjectApplication.class, args);
	}

	@GetMapping("/")
	public String welcome()
	{
		return "<h1>Welcome to TCS DevOps project</h1>";
	}
	
	@GetMapping("/about")
	public String aboutUs()
	{
		return "<h1>TCS is a global leader in IT services, consulting, and business solutions, undertaking thousands of projects worldwide across various industries. These projects range from large-scale e-governance programs to cutting-edge AI and cloud transformations for major corporations.</h1>";
	}
}
