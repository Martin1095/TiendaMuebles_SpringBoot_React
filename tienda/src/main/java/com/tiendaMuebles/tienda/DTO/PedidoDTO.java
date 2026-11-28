package com.tiendaMuebles.tienda.DTO;

import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class PedidoDTO {
    private Integer id_pedido;
    private LocalDateTime fecha;
    private Integer total;
    private Integer id_usuario;
    private Integer id_estado;
    private Integer id_metodo_pago;
    private List<DetallePedidoDTO> detalles;
}