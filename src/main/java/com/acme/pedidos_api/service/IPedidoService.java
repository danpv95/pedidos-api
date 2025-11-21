package com.acme.pedidos_api.service;

import com.acme.pedidos_api.dto.PedidoRequest;
import com.acme.pedidos_api.dto.PedidoResponse;

public interface IPedidoService {
    PedidoResponse procesarPedido(PedidoRequest request);
}