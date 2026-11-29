package com.tiendaMuebles.tienda.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String rol;
    private String nombre;
}