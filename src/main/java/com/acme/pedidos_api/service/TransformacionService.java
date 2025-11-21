package com.acme.pedidos_api.service;


import com.acme.pedidos_api.dto.PedidoRequest;
import com.acme.pedidos_api.dto.PedidoResponse;
import com.acme.pedidos_api.xml.EnvioPedidoRequest;
import com.acme.pedidos_api.xml.EnvioPedidoResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.stereotype.Service;

import java.io.StringReader;
import java.io.StringWriter;

@Service
public class TransformacionService implements ITransformacionService{

    @Override
    public String jsonToXml(PedidoRequest request) throws JAXBException {
        EnvioPedidoRequest xmlRequest = new EnvioPedidoRequest();

        EnvioPedidoRequest.Body body = new EnvioPedidoRequest.Body();
        EnvioPedidoRequest.EnvioPedidoAcme acme = new EnvioPedidoRequest.EnvioPedidoAcme();
        EnvioPedidoRequest.EnvioPedidoRequestData data = new EnvioPedidoRequest.EnvioPedidoRequestData();

        data.setPedido(request.getNumPedido());
        data.setCantidad(request.getCantidadPedido());
        data.setEan(request.getCodigoEAN());
        data.setProducto(request.getNombreProducto());
        data.setCedula(request.getNumDocumento());
        data.setDireccion(request.getDireccion());

        acme.setEnvioPedidoRequest(data);
        body.setEnvioPedidoAcme(acme);
        xmlRequest.setBody(body);

        JAXBContext context = JAXBContext.newInstance(EnvioPedidoRequest.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        StringWriter writer = new StringWriter();
        marshaller.marshal(xmlRequest, writer);
        return writer.toString();
    }

    @Override
    public PedidoResponse xmlToJson(String xmlResponse) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(EnvioPedidoResponse.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        StringReader reader = new StringReader(xmlResponse);
        EnvioPedidoResponse response = (EnvioPedidoResponse) unmarshaller.unmarshal(reader);

        EnvioPedidoResponse.EnvioPedidoResponseData data =
                response.getBody().getEnvioPedidoAcmeResponse().getEnvioPedidoResponse();

        return new PedidoResponse(data.getCodigo(), data.getMensaje());
    }
}
