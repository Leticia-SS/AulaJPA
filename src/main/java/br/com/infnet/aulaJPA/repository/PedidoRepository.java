package br.com.infnet.aulaJPA.repository;

import br.com.infnet.aulaJPA.dto.PedidoResumoDTO;
import br.com.infnet.aulaJPA.model.Pedido;
import br.com.infnet.aulaJPA.model.StatusCliente;
import br.com.infnet.aulaJPA.model.StatusPedido;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;

public interface PedidoRepository
        extends JpaRepository<Pedido,Long> {

    List<Pedido> findByCriadoEmBetween(LocalDateTime inicio, LocalDateTime fim);
    List<Pedido> findByStatusAndCriadoEmBetween(StatusPedido status, LocalDateTime inicio, LocalDateTime fim);
    @Query("""
            select p
            from Pedido p
            join p.cliente c
            where c.status = :status
            order by p.criadoEm desc
            """)
    List<Pedido> buscarPedidosPorStatusDoCliente(@Param("status")StatusCliente status);


    @Query("""
            select p from Pedido p JOIN FETCH p.itens
            """)
    List<Pedido> buscarComItens();

    @EntityGraph(attributePaths = {"items"})
    List<Pedido> findAll();
    @EntityGraph(value = "Pedido.comItems")
    List<Pedido> findAllComItens();

    @EntityGraph(value = "Pedido.comItemsECliente")
    List<Pedido> findAllComItensECliente();

    @Query("select count(p) from Pedido p where p.status = :status")
    long contarPorStatus(@Param("status") StatusPedido status);

    @Query("""
            select br.com.infnet.aulaJPA.dto.PedidoResumoDTO(
                p.id, c.nome, p.status, p.criadoEm,sum(i.quantidade)
            )
            from Pedido p
            join fetch p.cliente c
            join fetch p.items i
            where p.status = :status
            group by p.id, c.nome,p.status p.criadoEm
            order by p.criadoEm desc
            """)
    List<PedidoResumoDTO> buscarResumoPorStatus(@Param("status") StatusPedido status);

    @Query(value = """
       with vendas as (
         select
           p.id as produto_id,
           p.nome as produto_nome,
           sum(i.quantidade) as total_qtd
         from itens_pedido i
         join produtos p on p.id = i.produto_id
         join pedidos pe on pe.id = i.pedido_id
         where pe.criado_em between :inicio and :fim
         group by p.id, p.nome
       )
       select *
       from (
         select
           v.*,
           dense_rank() over (order by v.total_qtd desc) as ranking
         from vendas v
       ) x
       where x.ranking <= 5
       order by x.total_qtd desc
       """, nativeQuery = true)
    List<Object[]> topProdutos(@Param("inicio") java.time.LocalDateTime inicio,
                               @Param("fim") java.time.LocalDateTime fim);
}
/*
select * from pedido where status = '?' and criadoEm Between(data1,data1)

select * from alunos where nota > 5 limit 1 -> 1 Row

select
 */
/*
        List<usuario> <- findByEmail
        Optional<usuario> <- findByEmail

        findByCampo[AND|OR]
        findByCampoGreaterThan, LessThan EndingWith Like LikeIgnoringCase
        findByCampoIn NotIn
        findByAtivoTrue
        findByCampoGreaterThanTop1

    windowfunction

    findTop10ByClienteStatusAndStatusInAndCriadoEmBetweenOrderByCriadoEmASC

    INNER JOIN
    RIGHT JOIN
    LEFT JOIN
    FULL JOIN

 */