package com.example.dynamicapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
		"com.me",  // bean-lifecycle-project
		"com.example.**", // dynamic-api-project
})
public class DynamicApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DynamicApiApplication.class, args);
	}

}
