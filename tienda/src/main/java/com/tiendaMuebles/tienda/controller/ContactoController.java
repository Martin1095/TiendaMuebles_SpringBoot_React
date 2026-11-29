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

import com.tiendaMuebles.tienda.DTO.ContactoDTO;
import com.tiendaMuebles.tienda.service.ContactoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/contactos")
@Tag(name = "Contactos", description = "CRUD de mensajes de contacto")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @GetMapping
    @Operation(summary = "Listar mensajes de contacto")
    public List<ContactoDTO> listar() {
        return contactoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public ContactoDTO buscar(@PathVariable Integer id) {
        return contactoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<ContactoDTO> crear(@RequestBody ContactoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contactoService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public ContactoDTO actualizar(@PathVariable Integer id, @RequestBody ContactoDTO dto) {
        return contactoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        contactoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
