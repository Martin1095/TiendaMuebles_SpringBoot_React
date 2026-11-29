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

import com.tiendaMuebles.tienda.DTO.MetodoPagoDTO;
import com.tiendaMuebles.tienda.service.MetodoPagoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/metodos-pago")
@Tag(name = "Metodos de pago", description = "CRUD de métodos de pago")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @GetMapping
    @Operation(summary = "Listar métodos de pago")
    public List<MetodoPagoDTO> listar() {
        return metodoPagoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public MetodoPagoDTO buscar(@PathVariable Integer id) {
        return metodoPagoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<MetodoPagoDTO> crear(@RequestBody MetodoPagoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(metodoPagoService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public MetodoPagoDTO actualizar(@PathVariable Integer id, @RequestBody MetodoPagoDTO dto) {
        return metodoPagoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        metodoPagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
