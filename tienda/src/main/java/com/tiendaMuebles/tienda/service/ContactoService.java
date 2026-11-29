package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.ContactoDTO;
import com.tiendaMuebles.tienda.model.Contacto;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;
import com.tiendaMuebles.tienda.repository.ContactoRepository;;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<ContactoDTO> listar() {
        return contactoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public ContactoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public ContactoDTO guardar(ContactoDTO dto) {
        Contacto entidad = new Contacto();
        copiarDatos(dto, entidad);
        return convertirADTO(contactoRepository.save(entidad));
    }

    public ContactoDTO actualizar(Integer id, ContactoDTO dto) {
        Contacto entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(contactoRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        contactoRepository.delete(obtener(id));
    }

    private Contacto obtener(Integer id) {
        return contactoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Contacto no encontrado con id " + id));
    }

    private void copiarDatos(ContactoDTO dto, Contacto entidad) {
        entidad.setAsunto(dto.getAsunto());
        entidad.setMensaje(dto.getMensaje());
        if (dto.getId_usuario() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_usuario es obligatorio");
        }
        Usuario usuario = usuarioRepository.findById(dto.getId_usuario()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado con id " + dto.getId_usuario()));
        entidad.setUsuario(usuario);
    }

    private ContactoDTO convertirADTO(Contacto e) {
        ContactoDTO dto = new ContactoDTO();
        dto.setId_contacto(e.getId_contacto());
        dto.setAsunto(e.getAsunto());
        dto.setMensaje(e.getMensaje());
        dto.setId_usuario(e.getUsuario().getId_usuario());
        return dto;
    }
}
