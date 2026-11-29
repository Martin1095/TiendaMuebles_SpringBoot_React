package com.tiendaMuebles.tienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tiendaMuebles.tienda.DTO.DetallePedidoDTO;
import com.tiendaMuebles.tienda.model.DetallePedido;
import com.tiendaMuebles.tienda.model.Pedido;
import com.tiendaMuebles.tienda.model.Producto;
import com.tiendaMuebles.tienda.repository.ProductoRepository;
import com.tiendaMuebles.tienda.repository.PedidoRepository;
import com.tiendaMuebles.tienda.repository.DetallePedidoRepository;

@Service
public class DetallePedidoService {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<DetallePedidoDTO> listar() {
        return detallePedidoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public DetallePedidoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    public DetallePedidoDTO guardar(DetallePedidoDTO dto) {
        DetallePedido entidad = new DetallePedido();
        copiarDatos(dto, entidad);
        return convertirADTO(detallePedidoRepository.save(entidad));
    }

    public DetallePedidoDTO actualizar(Integer id, DetallePedidoDTO dto) {
        DetallePedido entidad = obtener(id);
        copiarDatos(dto, entidad);
        return convertirADTO(detallePedidoRepository.save(entidad));
    }

    public void eliminar(Integer id) {
        detallePedidoRepository.delete(obtener(id));
    }

    private DetallePedido obtener(Integer id) {
        return detallePedidoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalle de pedido no encontrado con id " + id));
    }

    private void copiarDatos(DetallePedidoDTO dto, DetallePedido entidad) {
        entidad.setCantidad(dto.getCantidad());
        entidad.setPrecio_unitario(dto.getPrecio_unitario());
        if (dto.getId_pedido() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_pedido es obligatorio");
        }
        Pedido pedido = pedidoRepository.findById(dto.getId_pedido()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con id " + dto.getId_pedido()));
        entidad.setPedido(pedido);
        if (dto.getId_producto() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_producto es obligatorio");
        }
        Producto producto = productoRepository.findById(dto.getId_producto()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado con id " + dto.getId_producto()));
        entidad.setProducto(producto);
    }

    private DetallePedidoDTO convertirADTO(DetallePedido e) {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        dto.setId_detalle_pedido(e.getId_detalle_pedido());
        dto.setCantidad(e.getCantidad());
        dto.setPrecio_unitario(e.getPrecio_unitario());
        dto.setId_pedido(e.getPedido().getId_pedido());
        dto.setId_producto(e.getProducto().getId_producto());
        return dto;
    }
}
