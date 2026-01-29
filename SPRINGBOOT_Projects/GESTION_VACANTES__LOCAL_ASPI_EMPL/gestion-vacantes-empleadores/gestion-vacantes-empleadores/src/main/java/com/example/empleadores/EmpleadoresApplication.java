package com.example.empleadores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmpleadoresApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmpleadoresApplication.class, args);
		System.out.println("==============================================");
		System.out.println("🚀 Módulo EMPLEADORES iniciado correctamente");
		System.out.println("📍 URL: http://localhost:8080/empleadores");
		System.out.println("==============================================");
	}
}

