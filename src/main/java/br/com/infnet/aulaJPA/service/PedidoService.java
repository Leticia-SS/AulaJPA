package br.com.infnet.aulaJPA.service;

import br.com.infnet.aulaJPA.model.Pedido;
import br.com.infnet.aulaJPA.model.StatusPedido;
import br.com.infnet.aulaJPA.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public List<Pedido> findAtivosByData(LocalDateTime inicio, LocalDateTime fim){
        return pedidoRepository.findByStatusAndCriadoEmBetween(StatusPedido.CRIADO,inicio,fim);
    }

}
