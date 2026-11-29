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

import com.tiendaMuebles.tienda.DTO.ImagenesTutorialDTO;
import com.tiendaMuebles.tienda.service.ImagenesTutorialService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/imagenes-tutorial")
@Tag(name = "Imagenes de tutorial", description = "CRUD de imágenes de tutoriales")
public class ImagenesTutorialController {

    @Autowired
    private ImagenesTutorialService imagenesTutorialService;

    @GetMapping
    @Operation(summary = "Listar imágenes de tutoriales")
    public List<ImagenesTutorialDTO> listar() {
        return imagenesTutorialService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public ImagenesTutorialDTO buscar(@PathVariable Integer id) {
        return imagenesTutorialService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<ImagenesTutorialDTO> crear(@RequestBody ImagenesTutorialDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(imagenesTutorialService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public ImagenesTutorialDTO actualizar(@PathVariable Integer id, @RequestBody ImagenesTutorialDTO dto) {
        return imagenesTutorialService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        imagenesTutorialService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
