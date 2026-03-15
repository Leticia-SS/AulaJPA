package br.com.infnet.aulaJPA.dto;

import br.com.infnet.aulaJPA.model.StatusPedido;

import java.time.LocalDateTime;

public record PedidoResumoDTO(Long pedidoId, String clienteNome,
                              StatusPedido status,
                              LocalDateTime criadoEm,
                              long totalItens) {
}
