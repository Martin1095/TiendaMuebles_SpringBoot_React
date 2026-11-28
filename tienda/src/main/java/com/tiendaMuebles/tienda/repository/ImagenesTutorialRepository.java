package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tiendaMuebles.tienda.model.ImagenesTutorial;

@Repository 
public interface ImagenesTutorialRepository extends JpaRepository<ImagenesTutorial, Integer>{
}