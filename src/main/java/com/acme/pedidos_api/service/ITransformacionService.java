package com.acme.pedidos_api.service;

import com.acme.pedidos_api.dto.PedidoRequest;
import com.acme.pedidos_api.dto.PedidoResponse;
import jakarta.xml.bind.JAXBException;

public interface ITransformacionService {
    String jsonToXml(PedidoRequest request) throws JAXBException;
    PedidoResponse xmlToJson(String xmlResponse) throws JAXBException;
}