package com.acme.pedidos_api.service;

import com.acme.pedidos_api.dto.PedidoRequest;
import com.acme.pedidos_api.dto.PedidoResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TransformacionServiceTest {

    private final TransformacionService service = new TransformacionService();

    @Test
    void testJsonToXml_DebeGenerarXmlValido() throws Exception {
        // GIVEN
        PedidoRequest request = new PedidoRequest();
        request.setNumPedido("123");
        request.setCantidadPedido(5);
        request.setCodigoEAN("EAN-999");
        request.setNombreProducto("Silla Gamer");
        request.setNumDocumento("1001");
        request.setDireccion("Calle Falsa 123");

        // WHEN
        String xmlResult = service.jsonToXml(request);

        // THEN
        Assertions.assertNotNull(xmlResult);
        Assertions.assertTrue(xmlResult.contains("<pedido>123</pedido>"));
        Assertions.assertTrue(xmlResult.contains("<Cantidad>5</Cantidad>"));
        Assertions.assertTrue(xmlResult.contains("http://schemas.xmlsoap.org/soap/envelope/"));
    }

    @Test
    void testXmlToJson_DebeMapearRespuestaCorrectamente() throws Exception {
        // GIVEN
        String xmlResponse = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
               <soapenv:Header/>
               <soapenv:Body>
                  <env:EnvioPedidoAcmeResponse>
                     <EnvioPedidoResponse>
                        <Codigo>OK-200</Codigo>
                        <Mensaje>Procesado</Mensaje>
                     </EnvioPedidoResponse>
                  </env:EnvioPedidoAcmeResponse>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        // WHEN
        PedidoResponse response = service.xmlToJson(xmlResponse);

        // THEN
        Assertions.assertEquals("OK-200", response.getCodigoEnvio());
        Assertions.assertEquals("Procesado", response.getEstado());
    }
}