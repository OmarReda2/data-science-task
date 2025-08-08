package com.myApp.logicService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class logicServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(logicServiceApplication.class, args);
	}

}
