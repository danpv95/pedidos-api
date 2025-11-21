package com.acme.pedidos_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import lombok.Data;

@Data
public class EnviarPedidoResponse {
    @JsonProperty("enviarPedidoRespuesta")
    private PedidoResponse enviarPedidoRespuesta;
}
