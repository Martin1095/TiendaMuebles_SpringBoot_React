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

import com.tiendaMuebles.tienda.DTO.VideosDTO;
import com.tiendaMuebles.tienda.service.VideosService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/videos")
@Tag(name = "Videos", description = "CRUD de videos de tutoriales")
public class VideosController {

    @Autowired
    private VideosService videosService;

    @GetMapping
    @Operation(summary = "Listar videos de tutoriales")
    public List<VideosDTO> listar() {
        return videosService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public VideosDTO buscar(@PathVariable Integer id) {
        return videosService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<VideosDTO> crear(@RequestBody VideosDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(videosService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public VideosDTO actualizar(@PathVariable Integer id, @RequestBody VideosDTO dto) {
        return videosService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        videosService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
