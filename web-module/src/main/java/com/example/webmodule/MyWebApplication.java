package com.example.webmodule;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
		scanBasePackages = "com.example"
		)
public class MyWebApplication {

	public static void main(String[] args)
	{
		
			SpringApplication.run(MyWebApplication.class, args);
	}
	
}
