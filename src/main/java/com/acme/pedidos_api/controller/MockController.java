package com.acme.pedidos_api.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/mock")
@Hidden
public class MockController {

    @PostMapping(value = "/soap-service", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> simularRespuestaSoap(@RequestBody String requestXml) {

        log.info("--- [MOCK] Recibida solicitud SOAP Externa ---");
        log.debug("Payload recibido: {}", requestXml);

        String soapResponse = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
               <soapenv:Header/>
               <soapenv:Body>
                  <env:EnvioPedidoAcmeResponse>
                     <EnvioPedidoResponse>
                        <Codigo>80375472</Codigo>
                        <Mensaje>Entregado exitosamente al cliente</Mensaje>
                     </EnvioPedidoResponse>
                  </env:EnvioPedidoAcmeResponse>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        return ResponseEntity.ok(soapResponse);
    }
}