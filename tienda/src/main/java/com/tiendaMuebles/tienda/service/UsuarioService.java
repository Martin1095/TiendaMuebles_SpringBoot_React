package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.UsuarioDTO;
import com.tiendaMuebles.tienda.model.Rol;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.RolRepository;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<UsuarioDTO> listar() {
        return usuarioRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public UsuarioDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public UsuarioDTO guardar(UsuarioDTO dto) {
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setCorreo(dto.getCorreo());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol(buscarRol(dto.getId_rol()));
        return convertirADTO(usuarioRepository.save(usuario));
    }

    public UsuarioDTO actualizar(Integer id, UsuarioDTO dto) {
        Usuario usuario = obtener(id);
        if (dto.getCorreo() != null && !dto.getCorreo().equals(usuario.getCorreo())
                && usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        if (dto.getNombre() != null) {
            usuario.setNombre(dto.getNombre());
        }
        if (dto.getCorreo() != null) {
            usuario.setCorreo(dto.getCorreo());
        }
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        if (dto.getId_rol() != null) {
            usuario.setRol(buscarRol(dto.getId_rol()));
        }
        return convertirADTO(usuarioRepository.save(usuario));
    }

    public void eliminar(Integer id) {
        usuarioRepository.delete(obtener(id));
    }

    private Usuario obtener(Integer id) {
        return usuarioRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado con id " + id));
    }

    private Rol buscarRol(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_rol es obligatorio");
        }
        return rolRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado con id " + id));
    }

    // La contraseña nunca se devuelve
    private UsuarioDTO convertirADTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId_usuario(u.getId_usuario());
        dto.setNombre(u.getNombre());
        dto.setCorreo(u.getCorreo());
        dto.setId_rol(u.getRol().getId_rol());
        return dto;
    }
}
