package br.com.baozistore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Corpo JSON recebido no POST/PUT de pedidos.
 * Exemplo: { "clienteId": 1, "produtoId": 1, "quantidade": 12 }
 */
public record PedidoRequest(
        @NotNull(message = "clienteId e obrigatorio") Long clienteId,
        @NotNull(message = "produtoId e obrigatorio") Long produtoId,
        @NotNull(message = "quantidade e obrigatoria")
        @Min(value = 1, message = "A quantidade deve ser no minimo 1") Integer quantidade) {
}
