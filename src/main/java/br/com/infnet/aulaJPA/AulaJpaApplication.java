package br.com.infnet.aulaJPA;

import br.com.infnet.aulaJPA.model.Aluno;
import br.com.infnet.aulaJPA.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AulaJpaApplication {
    @Autowired
	public static void main(String[] args) {


        SpringApplication.run(AulaJpaApplication.class, args);
	}

}
