package com.tiendaMuebles.tienda.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tiendaMuebles.tienda.model.Usuario;

@Repository 
public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    
}
