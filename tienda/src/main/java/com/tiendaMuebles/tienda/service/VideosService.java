package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.VideosDTO;
import com.tiendaMuebles.tienda.model.Videos;
import com.tiendaMuebles.tienda.model.Tutoriales;
import com.tiendaMuebles.tienda.repository.VideosRepository;
import com.tiendaMuebles.tienda.repository.TutorialesRepository;

@Service
public class VideosService {

    @Autowired
    private VideosRepository videosRepository;

    @Autowired
    private TutorialesRepository tutorialesRepository;

    public List<VideosDTO> listar() {
        return videosRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public VideosDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public VideosDTO guardar(VideosDTO dto) {
        Videos entidad = new Videos();
        copiarDatos(dto, entidad);
        return convertirADTO(videosRepository.save(entidad));
    }

    public VideosDTO actualizar(Integer id, VideosDTO dto) {
        Videos entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(videosRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        videosRepository.delete(obtener(id));
    }

    private Videos obtener(Integer id) {
        return videosRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Video no encontrado con id " + id));
    }

    private void copiarDatos(VideosDTO dto, Videos entidad) {
        entidad.setUrl(dto.getUrl());
        if (dto.getId_tutorial() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_tutorial es obligatorio");
        }
        Tutoriales tutorial = tutorialesRepository.findById(dto.getId_tutorial()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutoriales no encontrado con id " + dto.getId_tutorial()));
        entidad.setTutorial(tutorial);
    }

    private VideosDTO convertirADTO(Videos e) {
        VideosDTO dto = new VideosDTO();
        dto.setId_video(e.getId_video());
        dto.setUrl(e.getUrl());
        dto.setId_tutorial(e.getTutorial().getId_tutorial());
        return dto;
    }
}
