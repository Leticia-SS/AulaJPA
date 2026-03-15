package br.com.infnet.aulaJPA;

import br.com.infnet.aulaJPA.model.Aluno;
import br.com.infnet.aulaJPA.repository.AlunoRepository;
import br.com.infnet.aulaJPA.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class AulaJpaApplicationTests {
    @Autowired
    AlunoRepository repository;
    @Autowired
    ProdutoService service;

	@Test
	void contextLoads() {
        List<Aluno> all = repository.findAll();
        Aluno aluno = new Aluno();
        aluno.setNome("Leonardo");

        repository.save(aluno);
         all = repository.findAll();
        System.out.println(all);


        service.findByNome("Leo");


    }

}
