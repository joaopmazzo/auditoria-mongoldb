package br.com.joaopmazzo.auditoria_mongodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class AuditoriaMongodbApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuditoriaMongodbApplication.class, args);
	}

}
