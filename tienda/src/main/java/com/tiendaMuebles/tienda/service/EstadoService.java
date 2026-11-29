package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.EstadoDTO;
import com.tiendaMuebles.tienda.model.Estado;
import com.tiendaMuebles.tienda.repository.EstadoRepository;

@Service
public class EstadoService {

    @Autowired
    private EstadoRepository estadoRepository;

    public List<EstadoDTO> listar() {
        return estadoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public EstadoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public EstadoDTO guardar(EstadoDTO dto) {
        Estado entidad = new Estado();
        copiarDatos(dto, entidad);
        return convertirADTO(estadoRepository.save(entidad));
    }

    public EstadoDTO actualizar(Integer id, EstadoDTO dto) {
        Estado entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(estadoRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        estadoRepository.delete(obtener(id));
    }

    private Estado obtener(Integer id) {
        return estadoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estado no encontrado con id " + id));
    }

    private void copiarDatos(EstadoDTO dto, Estado entidad) {
        entidad.setNombre(dto.getNombre());
    }

    private EstadoDTO convertirADTO(Estado e) {
        EstadoDTO dto = new EstadoDTO();
        dto.setId_estado(e.getId_estado());
        dto.setNombre(e.getNombre());
        return dto;
    }
}
