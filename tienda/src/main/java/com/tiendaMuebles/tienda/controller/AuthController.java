package com.tiendaMuebles.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.tiendaMuebles.tienda.DTO.AuthResponse;
import com.tiendaMuebles.tienda.DTO.LoginRequest;
import com.tiendaMuebles.tienda.DTO.UsuarioDTO;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.RolRepository;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;
import com.tiendaMuebles.tienda.security.JwtUtil;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticación", description = "Login, registro y renovación de token")
public class AuthController {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private RolRepository rolRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión")
    public AuthResponse login(@RequestBody LoginRequest req) {
        Usuario u = usuarioRepository.findByCorreo(req.getCorreo()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }
        return respuesta(u);
    }

    @PostMapping("/register")
    @Operation(summary = "Registrar un cliente")
    public ResponseEntity<AuthResponse> register(@RequestBody UsuarioDTO dto) {
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setCorreo(dto.getCorreo());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRol(rolRepository.findByNombre("CLIENTE").orElseThrow());
        usuarioRepository.save(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta(u));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Renovar el token")
    public AuthResponse refresh(Authentication authentication) {
        Usuario u = usuarioRepository.findByCorreo(authentication.getName()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));
        return respuesta(u);
    }

    private AuthResponse respuesta(Usuario u) {
        String rol = u.getRol().getNombre();
        return new AuthResponse(jwtUtil.generarToken(u.getCorreo(), rol), rol, u.getNombre());
    }
}