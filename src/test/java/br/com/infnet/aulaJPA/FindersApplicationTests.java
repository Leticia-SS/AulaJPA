package br.com.infnet.aulaJPA;




import br.com.infnet.aulaJPA.model.*;
import br.com.infnet.aulaJPA.repository.ClienteRepository;
import br.com.infnet.aulaJPA.repository.PedidoRepository;
import br.com.infnet.aulaJPA.repository.ProdutoRepository;
import jakarta.persistence.EntityManager;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@SpringBootTest
public class FindersApplicationTests {
    @Autowired
    EntityManager em;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    private Cliente cliente;
    private String emailUnico() {
        return "ana+" + System.nanoTime() + "@email.com";
    }
    @BeforeEach
    void setup() {
        // Criando Cliente
        cliente = clienteRepository.save(
                new Cliente("Ana Silva", emailUnico(), StatusCliente.ATIVO)
        );

        // Criando Produtos
        Produto p1 = produtoRepository.save(
                new Produto("Mouse Gamer", new BigDecimal("199.90"), true)
        );

        Produto p2 = produtoRepository.save(
                new Produto("Teclado Mecânico", new BigDecimal("399.90"), true)
        );

        Produto p3 = produtoRepository.save(
                new Produto("Monitor 27", new BigDecimal("1299.00"), false)
        );

        // Criando Pedido
        Pedido pedido = new Pedido(cliente, StatusPedido.PAGO);
        pedido.adicionarItem(p1, 2);
        pedido.adicionarItem(p2, 1);

        pedidoRepository.save(pedido);
        em.flush();
        em.clear();
    }
    @Test
    @DisplayName("Teste para analisar LAZY")
    @Transactional
    void testeGraph() {

        List<Pedido> pedidos = pedidoRepository.findAll();
        //List<Pedido> pedidos = pedidoRepository.buscarComItens();
        // Não expanda no debugger, não print pedido inteiro.
        for (Pedido p : pedidos) {
            System.out.println("ANTES: " + Hibernate.isInitialized(p.getItems()));
        }

        // Agora sim toca
        for (Pedido p : pedidos) {
           p.getItems().size();
        }

        for (Pedido p : pedidos) {
            System.out.println("DEPOIS: " + Hibernate.isInitialized(p.getItems()));
        }
    }

}
