package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ContactoDTO {
    private Integer id_contacto;
    private String asunto;
    private String mensaje;
    private Integer id_usuario;
}