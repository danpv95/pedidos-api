package com.acme.pedidos_api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "Envelope", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
@XmlAccessorType(XmlAccessType.FIELD)
public class EnvioPedidoResponse {

    @XmlElement(name = "Body", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
    private Body body;

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Body {
        @XmlElement(name = "EnvioPedidoAcmeResponse", namespace = "http://WSDLs/EnvioPedidos/EnvioPedidosAcme")
        private EnvioPedidoAcmeResponse envioPedidoAcmeResponse;
    }

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class EnvioPedidoAcmeResponse {
        @XmlElement(name = "EnvioPedidoResponse")
        private EnvioPedidoResponseData envioPedidoResponse;
    }

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class EnvioPedidoResponseData {
        @XmlElement(name = "Codigo")
        private String codigo;

        @XmlElement(name = "Mensaje")
        private String mensaje;
    }
}
