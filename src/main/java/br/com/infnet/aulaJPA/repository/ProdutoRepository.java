package br.com.infnet.aulaJPA.repository;

import br.com.infnet.aulaJPA.model.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProdutoRepository
        extends JpaRepository<Produto,Long> {

    List<Produto> findByNome(String nome);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByAtivo(Boolean ativo);
    List<Produto> findByPrecoGreaterThan(BigDecimal preco);
    List<Produto> findTop5ByAtivoTrueOrderByPrecoDesc();
    List<Produto> findByNomeContainingIgnoreCaseAndAtivoTrue(String nome);
    List<Produto> findByPrecoGreaterThanAndAtivoTrue(BigDecimal preco);
    Page<Produto> findByAtivoTrue(Pageable pageable);
    //Slice<Produto>
    Slice<Produto> findByAtivoTrue2(Pageable pageable);

    @Query("select p from Produto p where p.preco > ?1 and p.ativo ?2")
    List<Produto> buscarCarosAtivos(BigDecimal precoMinimo,
                                    boolean ativo);
    @Query(value = "select * from Produto p where p.preco > ?1 and p.ativo ?2", nativeQuery = true)
    List<Produto> buscarCarosAtivosNative(BigDecimal precoMinimo,
                                    boolean ativo);
    //selct geoLoc();

}
//<prefixo><distinct?><TOP|FIRST?><Numero?>By<Propriedade><Operdor>
// Prefixos:
/*
    findBy -> 1 ou Lista
    getBy -> Retorno unico
    countBy -> Long
    existsBy ->
    deleteBy
 */
/*
select * from produto where nome = ''
select * from produto where nome ilike '%nome%'
select * from produto where ativo = true
select * from produto where preco > 70
select * from produto where ativo = true order by preco desc limit 5
select * from produto where nome ilike '%nome%' and ativo = true
 */

