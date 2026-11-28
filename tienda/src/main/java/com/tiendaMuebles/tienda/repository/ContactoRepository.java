package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaMuebles.tienda.model.Contacto;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {
}
