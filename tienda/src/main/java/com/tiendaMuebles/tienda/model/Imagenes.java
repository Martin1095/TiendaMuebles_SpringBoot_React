package com.tiendaMuebles.tienda.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder 
@Entity 
@Table (name = "imagenes")
public class Imagenes{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_imagenes;

    @Column(nullable = false, length = 255)
    private String url;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_producto")
    private Producto producto;
}