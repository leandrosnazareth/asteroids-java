package com.leandrosnazareth.asteroids_java;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AsteroidsJavaApplication {

	public static void main(String[] args) {
		// SpringApplication.run(AsteroidsJavaApplication.class, args); // Comentei
		new Game().run(); // Iniciei o jogo
	}

}
