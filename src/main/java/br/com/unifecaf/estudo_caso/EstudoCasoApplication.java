package br.com.unifecaf.estudo_caso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class EstudoCasoApplication {

    public static void main(String[] args) {
        SpringApplication.run(EstudoCasoApplication.class, args);
    }


@Bean
	CommandLineRunner inicialization () {
		return args -> {
		System.out.println("O projeto esta no ar");

		};

}
}

