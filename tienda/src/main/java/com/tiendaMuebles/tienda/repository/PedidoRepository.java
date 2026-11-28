package com.tiendaMuebles.tienda.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tiendaMuebles.tienda.model.Pedido;

@Repository
public interface  PedidoRepository extends JpaRepository<Pedido, Integer> {
}
