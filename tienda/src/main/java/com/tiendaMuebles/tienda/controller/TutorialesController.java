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

import com.tiendaMuebles.tienda.DTO.TutorialesDTO;
import com.tiendaMuebles.tienda.service.TutorialesService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/tutoriales")
@Tag(name = "Tutoriales", description = "CRUD de tutoriales")
public class TutorialesController {

    @Autowired
    private TutorialesService tutorialesService;

    @GetMapping
    @Operation(summary = "Listar tutoriales")
    public List<TutorialesDTO> listar() {
        return tutorialesService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public TutorialesDTO buscar(@PathVariable Integer id) {
        return tutorialesService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<TutorialesDTO> crear(@RequestBody TutorialesDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tutorialesService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public TutorialesDTO actualizar(@PathVariable Integer id, @RequestBody TutorialesDTO dto) {
        return tutorialesService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        tutorialesService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
