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
import java.security.Principal;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;
import com.tiendaMuebles.tienda.model.Usuario;

import com.tiendaMuebles.tienda.DTO.PedidoDTO;
import com.tiendaMuebles.tienda.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/pedidos")
@Tag(name = "Pedidos", description = "CRUD de pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    @Operation(summary = "Listar pedidos")
    public List<PedidoDTO> listar() {
        return pedidoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id")
    public PedidoDTO buscar(@PathVariable Integer id) {
        return pedidoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<PedidoDTO> crear(
            @RequestBody PedidoDTO dto, Principal principal) {

        Usuario usuario = usuarioRepository
                .findByCorreo(principal.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        dto.setId_usuario(usuario.getId_usuario());
        dto.setId_estado(1);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.guardar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public PedidoDTO actualizar(@PathVariable Integer id, @RequestBody PedidoDTO dto) {
        return pedidoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
