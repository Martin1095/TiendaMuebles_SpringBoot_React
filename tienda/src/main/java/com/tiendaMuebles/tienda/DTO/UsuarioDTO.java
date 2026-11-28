package com.tiendaMuebles.tienda.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class UsuarioDTO {
    private Integer id_usuario;
    private String nombre;
    private String correo;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String contraseña;

    private Integer id_rol;
}