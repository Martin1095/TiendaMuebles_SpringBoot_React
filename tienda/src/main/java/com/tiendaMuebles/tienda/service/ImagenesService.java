package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.ImagenesDTO;
import com.tiendaMuebles.tienda.model.Imagenes;
import com.tiendaMuebles.tienda.repository.ImagenesRepository;
import com.tiendaMuebles.tienda.repository.ProductoRepository;
import com.tiendaMuebles.tienda.model.Producto;


@Service
public class ImagenesService {

    @Autowired
    private ImagenesRepository imagenesRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<ImagenesDTO> listar() {
        return imagenesRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public ImagenesDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public ImagenesDTO guardar(ImagenesDTO dto) {
        Imagenes entidad = new Imagenes();
        copiarDatos(dto, entidad);
        return convertirADTO(imagenesRepository.save(entidad));
    }

    public ImagenesDTO actualizar(Integer id, ImagenesDTO dto) {
        Imagenes entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(imagenesRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        imagenesRepository.delete(obtener(id));
    }

    private Imagenes obtener(Integer id) {
        return imagenesRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagen no encontrado con id " + id));
    }

    private void copiarDatos(ImagenesDTO dto, Imagenes entidad) {
        entidad.setUrl(dto.getUrl());
        if (dto.getId_producto() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_producto es obligatorio");
        }
        Producto producto = productoRepository.findById(dto.getId_producto()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado con id " + dto.getId_producto()));
        entidad.setProducto(producto);
    }

    private ImagenesDTO convertirADTO(Imagenes e) {
        ImagenesDTO dto = new ImagenesDTO();
        dto.setId_imagenes(e.getId_imagenes());
        dto.setUrl(e.getUrl());
        dto.setId_producto(e.getProducto().getId_producto());
        return dto;
    }
}
