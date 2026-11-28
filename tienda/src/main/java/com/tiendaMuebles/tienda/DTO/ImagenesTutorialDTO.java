package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ImagenesTutorialDTO {
    private Integer id_imagen_tutorial;
    private String url;
    private Integer id_tutorial;
}