package com.acme.pedidos_api.service;

import com.acme.pedidos_api.dto.PedidoRequest;
import com.acme.pedidos_api.dto.PedidoResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoService implements IPedidoService {

    private final ITransformacionService transformacionService;
    private final EnvioPedidoClient envioPedidoClient;

    @Override
    public PedidoResponse procesarPedido(PedidoRequest request) {
        try {

            log.info("Transformando JSON a XML para pedido: {}", request.getNumPedido());
            String xmlRequest = transformacionService.jsonToXml(request);
            log.debug("XML Request: {}", xmlRequest);

            log.info("Enviando pedido al servicio externo");
            String xmlResponse = envioPedidoClient.enviarPedido(xmlRequest);
            log.debug("XML Response: {}", xmlResponse);

            log.info("Transformando XML a JSON");
            PedidoResponse response = transformacionService.xmlToJson(xmlResponse);
            log.info("Pedido procesado exitosamente. Código: {}", response.getCodigoEnvio());

            return response;

        } catch (Exception e) {
            log.error("Error procesando pedido", e);
            throw new RuntimeException("Error procesando pedido: " + e.getMessage(), e);
        }
    }
}
