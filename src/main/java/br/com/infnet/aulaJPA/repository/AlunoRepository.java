package br.com.infnet.aulaJPA.repository;

import br.com.infnet.aulaJPA.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno,Long> {
}
//Query Derivation
