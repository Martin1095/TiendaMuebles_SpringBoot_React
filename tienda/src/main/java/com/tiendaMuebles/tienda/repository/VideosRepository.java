package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaMuebles.tienda.model.Videos;

@Repository 
public interface VideosRepository extends JpaRepository<Videos, Integer> { 
}
