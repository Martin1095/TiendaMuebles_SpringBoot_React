package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class CategoriaDTO {
    private Integer id_categoria;
    private String nombre;
}