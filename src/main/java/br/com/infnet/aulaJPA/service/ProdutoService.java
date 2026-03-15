package br.com.infnet.aulaJPA.service;

import br.com.infnet.aulaJPA.model.Produto;
import br.com.infnet.aulaJPA.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository repository;
    public void findByAtivo(int page,int size){
        PageRequest pag = PageRequest.of(page, size, Sort.by("preco").descending());
        Page<Produto> pagina = repository.findByAtivoTrue(pag);

        System.out.println("Itens na página: " + pagina.getNumberOfElements());
        System.out.println("Total geral: " + pagina.getTotalElements());
        System.out.println("Total de páginas: " + pagina.getTotalPages());
        System.out.println("Página atual: " + pagina.getNumber());
        System.out.println("Tem próxima? " + pagina.hasNext());


        Slice<Produto> fatia = repository.findByAtivoTrue2(pag);
        System.out.println("Itens retornados: " + fatia.getNumberOfElements());
        System.out.println("Página atual: " + fatia.getNumber());
        System.out.println("Tem próxima? " + fatia.hasNext());




    }
    public List<Produto> findAll(){
        return repository.findAll();
    }
    public List<Produto> findByNome(String nome){
       // return repository.findByNomeContainingIgnoreCase(nome);
        return repository.findByNome(nome);
    }

/*
Hibernate:
    select
        p1_0.id,
        p1_0.ativo,
        p1_0.nome,
        p1_0.preco
    from
        produto p1_0
    where
        upper(p1_0.nome) like upper(?) escape '\'


select * from pedidos offset 1 limit 6

slice(1,2)
1,2,3 tem proximo
slice(2,2)
[1,2,3,4,5,6,7]
3,4,5 tem proximo
slice(3,2)
5,6 7, tem proximo
slice(4,2)
7


    select
        p1_0.id,
        p1_0.ativo,
        p1_0.nome,
        p1_0.preco
    from
        produto p1_0
    where
        p1_0.nome=?

 */
}
