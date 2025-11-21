package com.acme.pedidos_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EnviarPedidoRequest {
    @NotNull(message = "El objeto enviarPedido es requerido")
    @Valid
    @JsonProperty("enviarPedido")
    private PedidoRequest enviarPedido;
}