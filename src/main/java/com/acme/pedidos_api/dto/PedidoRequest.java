package com.acme.pedidos_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PedidoRequest {
    @NotBlank(message = "El número de pedido es requerido")
    private String numPedido;

    @NotNull(message = "La cantidad es requerida")
    @Positive(message = "La cantidad debe ser mayor a 0")
    private Integer cantidadPedido;

    @NotBlank(message = "El código EAN es requerido")
    private String codigoEAN;

    @NotBlank(message = "El nombre del producto es requerido")
    private String nombreProducto;

    @NotBlank(message = "El número de documento es requerido")
    private String numDocumento;

    @NotBlank(message = "La dirección es requerida")
    private String direccion;
}
