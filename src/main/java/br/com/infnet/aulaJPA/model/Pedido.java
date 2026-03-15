package br.com.infnet.aulaJPA.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter@Setter
@NamedEntityGraph(
        name = "Pedido.comItems",
        attributeNodes = {
                @NamedAttributeNode("items")
        }
)
@NamedEntityGraph(
        name = "Pedido.comItemsECliente",
        attributeNodes = {
                @NamedAttributeNode("items"),
                @NamedAttributeNode("cliente")
        }
)
@NamedEntityGraph(
        name = "Pedido.comItensEProduto",
        attributeNodes = {
                @NamedAttributeNode(value = "items",subgraph = "itens-produto")
        },
        subgraphs = {
                @NamedSubgraph(name = "itens-produto",attributeNodes = {
                        @NamedAttributeNode("produto")
                })
        }
)
public class Pedido {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    private StatusPedido status = StatusPedido.CRIADO;
    private LocalDateTime criadoEm = LocalDateTime.now();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> items = new ArrayList<>();

    public Pedido(Cliente cliente, StatusPedido status) {
        this.cliente = cliente;
        this.status = status;
    }

    protected Pedido() {
    }

    public void adicionarItem(Produto produto, int quantidade){
        this.items.add(new ItemPedido(this,produto,quantidade));
    }
}

/*
id, cliente_id
 */
