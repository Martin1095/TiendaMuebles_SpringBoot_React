package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tiendaMuebles.tienda.model.Tutoriales;

@Repository 
public interface TutorialesRepository extends JpaRepository<Tutoriales, Integer>{   
}