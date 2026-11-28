package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tiendaMuebles.tienda.model.MetodoPago;

@Repository 
public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Integer>{
}