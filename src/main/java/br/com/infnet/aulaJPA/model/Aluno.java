package br.com.infnet.aulaJPA.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alunos_sao_jose",
        schema = "public"
        //uniqueConstraints = {
         //   @UniqueConstraint(name = "uk_aluno_nome", columnNames = "nome")
        //}
)
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "pedido_sql", sequenceName = "pedido_sequence")
    //Sequence =
    @Column(name = "mat")
    private Long matricula; //mat


    @Column(
            name = "nome_aluno",
            nullable = false,
            unique = false,
            length = 100,
            // pra tipos numericos precision = 10,
            insertable = true,
            updatable = true


    )
    private String nome;


    public Long getMatricula() {
        return matricula;
    }

    public void setMatricula(Long matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "matricula=" + matricula +
                ", nome='" + nome + '\'' +
                '}';
    }
}

//PlainOldJavaObject -> entity
//atributos privados
// get set pros atributos
// contrutor default

