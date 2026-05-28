package com.itb.inf2fm.pizzariadobigodudo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PizzariadobigodudoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PizzariadobigodudoApplication.class, args);
		System.out.println("Servidorrodando na porta 8080");
	}

}
