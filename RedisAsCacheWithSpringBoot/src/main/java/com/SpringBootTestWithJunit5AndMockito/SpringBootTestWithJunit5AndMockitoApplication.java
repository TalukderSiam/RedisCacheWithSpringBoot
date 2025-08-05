package com.SpringBootTestWithJunit5AndMockito;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.core.env.Environment;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
@EnableCaching
public class SpringBootTestWithJunit5AndMockitoApplication {

	@Autowired
	private Environment env;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootTestWithJunit5AndMockitoApplication.class, args);
	}

	@PostConstruct
public void showProfile() {
	System.out.println("\nActive Profiles: " + Arrays.toString(env.getActiveProfiles()) + "\n");

}
}
