package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaMuebles.tienda.model.Estado;

@Repository
public interface EstadoRepository extends JpaRepository<Estado, Integer> {
}
