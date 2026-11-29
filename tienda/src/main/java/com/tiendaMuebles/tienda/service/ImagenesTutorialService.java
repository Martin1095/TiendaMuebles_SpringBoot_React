package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.ImagenesTutorialDTO;
import com.tiendaMuebles.tienda.model.ImagenesTutorial;
import com.tiendaMuebles.tienda.repository.ImagenesTutorialRepository;
import com.tiendaMuebles.tienda.repository.TutorialesRepository;
import com.tiendaMuebles.tienda.model.Tutoriales;

@Service
public class ImagenesTutorialService {

    @Autowired
    private ImagenesTutorialRepository imagenesTutorialRepository;

    @Autowired
    private TutorialesRepository tutorialesRepository;

    public List<ImagenesTutorialDTO> listar() {
        return imagenesTutorialRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public ImagenesTutorialDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public ImagenesTutorialDTO guardar(ImagenesTutorialDTO dto) {
        ImagenesTutorial entidad = new ImagenesTutorial();
        copiarDatos(dto, entidad);
        return convertirADTO(imagenesTutorialRepository.save(entidad));
    }

    public ImagenesTutorialDTO actualizar(Integer id, ImagenesTutorialDTO dto) {
        ImagenesTutorial entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(imagenesTutorialRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        imagenesTutorialRepository.delete(obtener(id));
    }

    private ImagenesTutorial obtener(Integer id) {
        return imagenesTutorialRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagen de tutorial no encontrado con id " + id));
    }

    private void copiarDatos(ImagenesTutorialDTO dto, ImagenesTutorial entidad) {
        entidad.setUrl(dto.getUrl());
        if (dto.getId_tutorial() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_tutorial es obligatorio");
        }
        Tutoriales tutorial = tutorialesRepository.findById(dto.getId_tutorial()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Tutoriales no encontrado con id " + dto.getId_tutorial()));
        entidad.setTutorial(tutorial);
    }

    private ImagenesTutorialDTO convertirADTO(ImagenesTutorial e) {
        ImagenesTutorialDTO dto = new ImagenesTutorialDTO();
        dto.setId_imagen_tutorial(e.getId_imagen_tutorial());
        dto.setUrl(e.getUrl());
        dto.setId_tutorial(e.getTutorial().getId_tutorial());
        return dto;
    }
}
