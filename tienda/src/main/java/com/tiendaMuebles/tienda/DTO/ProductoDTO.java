package com.tiendaMuebles.tienda.DTO;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ProductoDTO {
    private Integer id_producto;
    private String nombre_producto;
    private String tipo_madera;
    private Double medida_ancho;
    private Double medida_altura;
    private Double medida_profundidad;
    private Double peso;
    private Integer precio;
    private String descripcion;
    private Boolean destacado;
    private List<Integer> id_categorias;
}