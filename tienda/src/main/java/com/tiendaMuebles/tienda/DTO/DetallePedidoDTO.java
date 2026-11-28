package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class DetallePedidoDTO {
    private Integer id_detalle_pedido;
    private Integer cantidad;
    private Integer precio_unitario;
    private Integer id_pedido;
    private Integer id_producto;
}