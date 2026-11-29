package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tiendaMuebles.tienda.model.Rol;
import java.util.Optional;

@Repository 
public interface RolRepository extends JpaRepository<Rol,Integer>{
    Optional<Rol> findByNombre(String nombre);
}