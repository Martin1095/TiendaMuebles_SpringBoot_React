package com.tiendaMuebles.tienda.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class LoginRequest {
    private String correo;
    private String password;
}