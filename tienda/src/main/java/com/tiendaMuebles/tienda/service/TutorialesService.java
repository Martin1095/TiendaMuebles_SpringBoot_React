package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.TutorialesDTO;
import com.tiendaMuebles.tienda.model.Tutoriales;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;
import com.tiendaMuebles.tienda.repository.TutorialesRepository;

@Service
public class TutorialesService {

    @Autowired
    private TutorialesRepository tutorialesRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<TutorialesDTO> listar() {
        return tutorialesRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public TutorialesDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public TutorialesDTO guardar(TutorialesDTO dto) {
        Tutoriales entidad = new Tutoriales();
        copiarDatos(dto, entidad);
        return convertirADTO(tutorialesRepository.save(entidad));
    }

    public TutorialesDTO actualizar(Integer id, TutorialesDTO dto) {
        Tutoriales entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(tutorialesRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        tutorialesRepository.delete(obtener(id));
    }

    private Tutoriales obtener(Integer id) {
        return tutorialesRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutorial no encontrado con id " + id));
    }

    private void copiarDatos(TutorialesDTO dto, Tutoriales entidad) {
        entidad.setTitulo(dto.getTitulo());
        entidad.setDescripcion(dto.getDescripcion());
        if (dto.getId_usuario() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_usuario es obligatorio");
        }
        Usuario usuario = usuarioRepository.findById(dto.getId_usuario()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado con id " + dto.getId_usuario()));
        entidad.setUsuario(usuario);
    }

    private TutorialesDTO convertirADTO(Tutoriales e) {
        TutorialesDTO dto = new TutorialesDTO();
        dto.setId_tutorial(e.getId_tutorial());
        dto.setTitulo(e.getTitulo());
        dto.setDescripcion(e.getDescripcion());
        dto.setId_usuario(e.getUsuario().getId_usuario());
        return dto;
    }
}
