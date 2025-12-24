package com.challenge.pseudu_gps;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.challenge.pseudu_gps.model.PontosInteresse;
import com.challenge.pseudu_gps.repository.PontosInteresseRepository;

@SpringBootApplication
public class PseuduGpsApplication implements CommandLineRunner{

	@Autowired
	private PontosInteresseRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(PseuduGpsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		repository.save(new PontosInteresse ("lanchonete", 27, 12));
		repository.save(new PontosInteresse ("posto", 31, 18));
		repository.save(new PontosInteresse ("joalheria", 15, 12));
		repository.save(new PontosInteresse ("floricultura", 19, 21));
		repository.save(new PontosInteresse ("pub", 12, 8));
		repository.save(new PontosInteresse ("supermercado", 23, 6));
		repository.save(new PontosInteresse ("churrascaria", 28, 2));
	}

}
