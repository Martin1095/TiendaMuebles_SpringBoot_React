package com.tiendaMuebles.tienda.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class VideosDTO {
    private Integer id_video;
    private String url;
    private Integer id_tutorial;
}