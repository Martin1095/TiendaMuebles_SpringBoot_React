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

import com.tiendaMuebles.tienda.DTO.EstadoDTO;
import com.tiendaMuebles.tienda.service.EstadoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/estados")
@Tag(name = "Estados", description = "CRUD de estados de pedido")
public class EstadoController {

    @Autowired
    private EstadoService estadoService;

    @GetMapping
    @Operation(summary = "Listar estados de pedido")
    public List<EstadoDTO> listar() {
        return estadoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public EstadoDTO buscar(@PathVariable Integer id) {
        return estadoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<EstadoDTO> crear(@RequestBody EstadoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estadoService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public EstadoDTO actualizar(@PathVariable Integer id, @RequestBody EstadoDTO dto) {
        return estadoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        estadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
