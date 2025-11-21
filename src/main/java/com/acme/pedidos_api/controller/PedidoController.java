package com.acme.pedidos_api.controller;

import com.acme.pedidos_api.dto.EnviarPedidoRequest;
import com.acme.pedidos_api.dto.EnviarPedidoResponse;
import com.acme.pedidos_api.dto.PedidoResponse;
import com.acme.pedidos_api.service.IPedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final IPedidoService pedidoService;

    @PostMapping("/enviar")
    public ResponseEntity<EnviarPedidoResponse> enviarPedido(
            @Valid @RequestBody EnviarPedidoRequest request) {

        PedidoResponse response = pedidoService.procesarPedido(request.getEnviarPedido());

        EnviarPedidoResponse wrapper = new EnviarPedidoResponse();
        wrapper.setEnviarPedidoRespuesta(response);

        return ResponseEntity.ok(wrapper);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("API ACME Pedidos - Funcionando correctamente");
    }
}
