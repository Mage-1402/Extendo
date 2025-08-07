package com.example.Student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
public class StudentAppli {

	public static void main(String[] args) {
		SpringApplication.run(StudentAppli.class, args);
	}
	@SpringBootApplication
	@ComponentScan(basePackages = {"com.example.Student", "Jwt"})
	public class StudentApplication {
	    public static void main(String[] args) {
	        SpringApplication.run(StudentAppli.class, args);
	    }
	}


}
