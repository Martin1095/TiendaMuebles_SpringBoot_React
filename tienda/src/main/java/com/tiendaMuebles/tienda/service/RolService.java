package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.RolDTO;
import com.tiendaMuebles.tienda.model.Rol;
import com.tiendaMuebles.tienda.repository.RolRepository;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<RolDTO> listar() {
        return rolRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public RolDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public RolDTO guardar(RolDTO dto) {
        Rol entidad = new Rol();
        copiarDatos(dto, entidad);
        return convertirADTO(rolRepository.save(entidad));
    }

    public RolDTO actualizar(Integer id, RolDTO dto) {
        Rol entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(rolRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        rolRepository.delete(obtener(id));
    }

    private Rol obtener(Integer id) {
        return rolRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado con id " + id));
    }

    private void copiarDatos(RolDTO dto, Rol entidad) {
        entidad.setNombre(dto.getNombre());
    }

    private RolDTO convertirADTO(Rol e) {
        RolDTO dto = new RolDTO();
        dto.setId_rol(e.getId_rol());
        dto.setNombre(e.getNombre());
        return dto;
    }
}
