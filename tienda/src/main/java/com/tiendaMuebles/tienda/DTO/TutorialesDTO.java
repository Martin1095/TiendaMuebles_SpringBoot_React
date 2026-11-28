package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class TutorialesDTO {
    private Integer id_tutorial;
    private String titulo;
    private String descripcion;
    private Integer id_usuario;
}
