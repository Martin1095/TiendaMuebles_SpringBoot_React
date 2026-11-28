package com.tiendaMuebles.tienda.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class RolDTO {
    private Integer id_rol;
    private String nombre;
}