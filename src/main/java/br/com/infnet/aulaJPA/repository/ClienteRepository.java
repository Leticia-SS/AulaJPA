package br.com.infnet.aulaJPA.repository;

import br.com.infnet.aulaJPA.model.Cliente;
import br.com.infnet.aulaJPA.model.StatusCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository
        extends JpaRepository<Cliente,Long> {

    Optional<Cliente> findTop1ByEmail(String email);
    //Se nãou houvesse unique

    @Query("select c from Cliente c where c.status = :status")
    List<Cliente> buscarPorStatus(@Param("status") StatusCliente status);






}
//select * from cliente where email = 'teste@teste.com'
// select * from cliente where email = 'ssw@teste' limit 1