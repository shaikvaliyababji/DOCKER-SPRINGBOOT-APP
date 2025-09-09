package com.klef.docker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class SpringBootDockerProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDockerProjectApplication.class, args);
		System.out.println("Hello Docker :)");
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

}
