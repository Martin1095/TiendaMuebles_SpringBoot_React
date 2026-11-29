package com.tiendaMuebles.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tiendaMuebles.tienda.model.Pedido;
import com.tiendaMuebles.tienda.model.DetallePedido;
import java.util.List;


@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {
    List<DetallePedido> findByPedido(Pedido pedido);
}
