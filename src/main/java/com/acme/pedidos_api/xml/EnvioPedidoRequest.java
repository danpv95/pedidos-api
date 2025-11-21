package com.acme.pedidos_api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "Envelope", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
@XmlAccessorType(XmlAccessType.FIELD)
public class EnvioPedidoRequest {

    @XmlElement(name = "Header", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
    private String header = "";

    @XmlElement(name = "Body", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
    private Body body;

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Body {
        @XmlElement(name = "EnvioPedidoAcme", namespace = "http://WSDLs/EnvioPedidos/EnvioPedidosAcme")
        private EnvioPedidoAcme envioPedidoAcme;
    }

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class EnvioPedidoAcme {
        @XmlElement(name = "EnvioPedidoRequest")
        private EnvioPedidoRequestData envioPedidoRequest;
    }

    @Data
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class EnvioPedidoRequestData {
        @XmlElement(name = "pedido")
        private String pedido;

        @XmlElement(name = "Cantidad")
        private Integer cantidad;

        @XmlElement(name = "EAN")
        private String ean;

        @XmlElement(name = "Producto")
        private String producto;

        @XmlElement(name = "Cedula")
        private String cedula;

        @XmlElement(name = "Direccion")
        private String direccion;
    }
}
