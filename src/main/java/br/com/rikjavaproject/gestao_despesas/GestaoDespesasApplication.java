package br.com.rikjavaproject.gestao_despesas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
public class GestaoDespesasApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaoDespesasApplication.class, args);
	}

}
