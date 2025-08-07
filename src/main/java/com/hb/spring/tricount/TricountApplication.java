package com.hb.spring.tricount;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
public class TricountApplication {

	public static void main(String[] args) {
		SpringApplication.run(TricountApplication.class, args);
	}

}
