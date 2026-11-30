package com.tiendaMuebles.tienda.service;

import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.ProductoDTO;
import com.tiendaMuebles.tienda.model.Producto;
import com.tiendaMuebles.tienda.repository.CategoriaRepository;
import com.tiendaMuebles.tienda.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<ProductoDTO> listar() {
        return productoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public ProductoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public ProductoDTO guardar(ProductoDTO dto) {
        Producto producto = new Producto();
        copiarDatos(dto, producto);
        return convertirADTO(productoRepository.save(producto));
    }

    public ProductoDTO actualizar(Integer id, ProductoDTO dto) {
        Producto producto = obtener(id);
        copiarDatos(dto, producto);
        return convertirADTO(productoRepository.save(producto));
    }

    public void eliminar(Integer id) {
        productoRepository.delete(obtener(id));
    }

    private Producto obtener(Integer id) {
        return productoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado con id " + id));
    }

    private void copiarDatos(ProductoDTO dto, Producto producto) {
        producto.setNombre_producto(dto.getNombre_producto());
        producto.setTipo_madera(dto.getTipo_madera());
        producto.setMedida_ancho(dto.getMedida_ancho());
        producto.setMedida_altura(dto.getMedida_altura());
        producto.setMedida_profundidad(dto.getMedida_profundidad());
        producto.setPeso(dto.getPeso());
        producto.setPrecio(dto.getPrecio());
        producto.setDescripcion(dto.getDescripcion());
        if (dto.getDestacado() != null) {
            producto.setDestacado(dto.getDestacado());
        }
        if (dto.getId_categorias() != null) {
            producto.setCategorias(new HashSet<>(categoriaRepository.findAllById(dto.getId_categorias())));
        }
    }


    private ProductoDTO convertirADTO(Producto p) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId_producto(p.getId_producto());
        dto.setNombre_producto(p.getNombre_producto());
        dto.setTipo_madera(p.getTipo_madera());
        dto.setMedida_ancho(p.getMedida_ancho());
        dto.setMedida_altura(p.getMedida_altura());
        dto.setMedida_profundidad(p.getMedida_profundidad());
        dto.setPeso(p.getPeso());
        dto.setPrecio(p.getPrecio());
        dto.setDescripcion(p.getDescripcion());
        dto.setDestacado(p.isDestacado());
        dto.setId_categorias(p.getCategorias().stream().map(c -> c.getId_categoria()).toList());
        return dto;
    }
}