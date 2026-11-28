package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ImagenesDTO {
    private Integer id_imagenes;
    private String url;
    private Integer id_producto;
}