package com.ico.paginas_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaginasWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaginasWebApplication.class, args);
		System.out.println("Ejecutando servidor en el puerto 8080...");
	}

}
