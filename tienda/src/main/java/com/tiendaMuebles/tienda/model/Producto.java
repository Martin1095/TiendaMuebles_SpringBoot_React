package com.tiendaMuebles.tienda.model;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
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
@Table (name = "producto")
public class Producto{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_producto;

    @Column(nullable = false, length = 100)
    private String nombre_producto;

    @Column(nullable = false)
    private String tipo_madera;

    @Column(nullable = false, length = 5)
    private Double medida_ancho;

    @Column(nullable = false, length = 5)
    private Double medida_altura;
    
    @Column(nullable = false, length = 5)
    private Double medida_profundidad;

    @Column(nullable = false, length = 5)
    private Double peso;

    @Column(nullable = false, length = 6)
    private int precio;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    @Builder.Default
    private boolean destacado = false;

    @ManyToMany
    @JoinTable(name = "categorias",
        joinColumns = @JoinColumn(name = "id_producto"),
        inverseJoinColumns = @JoinColumn(name = "id_categoria"))
    private Set<Categoria> categorias = new HashSet<>();
}