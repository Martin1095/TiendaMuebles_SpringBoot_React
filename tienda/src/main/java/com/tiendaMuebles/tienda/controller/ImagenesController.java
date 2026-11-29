package com.tiendaMuebles.tienda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tiendaMuebles.tienda.DTO.ImagenesDTO;
import com.tiendaMuebles.tienda.service.ImagenesService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/imagenes")
@Tag(name = "Imagenes", description = "CRUD de imágenes de productos")
public class ImagenesController {

    @Autowired
    private ImagenesService imagenesService;

    @GetMapping
    @Operation(summary = "Listar imágenes de productos")
    public List<ImagenesDTO> listar() {
        return imagenesService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public ImagenesDTO buscar(@PathVariable Integer id) {
        return imagenesService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<ImagenesDTO> crear(@RequestBody ImagenesDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(imagenesService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public ImagenesDTO actualizar(@PathVariable Integer id, @RequestBody ImagenesDTO dto) {
        return imagenesService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        imagenesService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
