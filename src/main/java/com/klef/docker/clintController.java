package com.klef.docker;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/dockerapi")
public class clintController {

	@Autowired
	private RestTemplate restTemplate;

	@GetMapping("/")
	public String home() {
		return "docker -spring boot demo";
	}

	@GetMapping("/klu")
	public String klu() {
		return "KL deaamed to br university";
	}

	@GetMapping("/userdata")
	public List<Object> userdata() {
		Object[] users = restTemplate.getForObject("https://jsonplaceholder.typicode.com/users", Object[].class);
		return Arrays.asList(users);
	}

	@GetMapping("/todo")
	public List<Object> todo() {
		Object[] todos = restTemplate.getForObject("https://jsonplaceholder.typicode.com/todos", Object[].class);
		return Arrays.asList(todos);
	}

}
