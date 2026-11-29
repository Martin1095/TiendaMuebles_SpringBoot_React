package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.CategoriaDTO;
import com.tiendaMuebles.tienda.model.Categoria;
import com.tiendaMuebles.tienda.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaDTO> listar() {
        return categoriaRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public CategoriaDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public CategoriaDTO guardar(CategoriaDTO dto) {
        Categoria entidad = new Categoria();
        copiarDatos(dto, entidad);
        return convertirADTO(categoriaRepository.save(entidad));
    }

    public CategoriaDTO actualizar(Integer id, CategoriaDTO dto) {
        Categoria entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(categoriaRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        categoriaRepository.delete(obtener(id));
    }

    private Categoria obtener(Integer id) {
        return categoriaRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrado con id " + id));
    }

    private void copiarDatos(CategoriaDTO dto, Categoria entidad) {
        entidad.setNombre(dto.getNombre());
    }

    private CategoriaDTO convertirADTO(Categoria e) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId_categoria(e.getId_categoria());
        dto.setNombre(e.getNombre());
        return dto;
    }
}
