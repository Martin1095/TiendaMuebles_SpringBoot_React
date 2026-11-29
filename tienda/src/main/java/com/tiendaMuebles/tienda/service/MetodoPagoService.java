package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.MetodoPagoDTO;
import com.tiendaMuebles.tienda.model.MetodoPago;
import com.tiendaMuebles.tienda.repository.MetodoPagoRepository;

@Service
public class MetodoPagoService {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    public List<MetodoPagoDTO> listar() {
        return metodoPagoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public MetodoPagoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public MetodoPagoDTO guardar(MetodoPagoDTO dto) {
        MetodoPago entidad = new MetodoPago();
        copiarDatos(dto, entidad);
        return convertirADTO(metodoPagoRepository.save(entidad));
    }

    public MetodoPagoDTO actualizar(Integer id, MetodoPagoDTO dto) {
        MetodoPago entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(metodoPagoRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        metodoPagoRepository.delete(obtener(id));
    }

    private MetodoPago obtener(Integer id) {
        return metodoPagoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Método de pago no encontrado con id " + id));
    }

    private void copiarDatos(MetodoPagoDTO dto, MetodoPago entidad) {
        entidad.setNombre(dto.getNombre());
    }

    private MetodoPagoDTO convertirADTO(MetodoPago e) {
        MetodoPagoDTO dto = new MetodoPagoDTO();
        dto.setId_metodo_pago(e.getId_metodo_pago());
        dto.setNombre(e.getNombre());
        return dto;
    }
}
