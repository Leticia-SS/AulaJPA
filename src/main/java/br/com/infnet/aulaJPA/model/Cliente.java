package br.com.infnet.aulaJPA.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter@Setter
@Table(name = "clientes")
public class Cliente {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, unique = true)
    private String email;
    @Enumerated(EnumType.STRING)
    //@Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private StatusCliente status = StatusCliente.ATIVO;

    public Cliente(String nome, String email, StatusCliente status) {
        this.nome = nome;
        this.email = email;
        this.status = status;
    }

    protected Cliente() {
    }
}
//select * from cliente where status = 1
//select * from cliente where status = 'ATIVO!!das'
//select * from cliente where status like 'ATIVO%'

/*
CODIGO
1 BLOQUEADO
2 ATIVO

CLIENTE
LEO 1

 */

