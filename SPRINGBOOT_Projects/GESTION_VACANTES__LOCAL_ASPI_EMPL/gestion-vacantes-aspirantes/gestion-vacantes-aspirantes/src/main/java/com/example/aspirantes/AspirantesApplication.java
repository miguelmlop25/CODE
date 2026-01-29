package com.example.aspirantes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AspirantesApplication {

	public static void main(String[] args) {
		SpringApplication.run(AspirantesApplication.class, args);
		System.out.println("==============================================");
		System.out.println("🚀 Módulo ASPIRANTES iniciado correctamente");
		System.out.println("📍 URL: http://localhost:8081/aspirantes");
		System.out.println("==============================================");
	}
}