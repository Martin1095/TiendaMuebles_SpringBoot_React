package com.tiendaMuebles.tienda.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.tiendaMuebles.tienda.DTO.DetallePedidoDTO;
import com.tiendaMuebles.tienda.DTO.PedidoDTO;
import com.tiendaMuebles.tienda.model.DetallePedido;
import com.tiendaMuebles.tienda.model.Estado;
import com.tiendaMuebles.tienda.model.MetodoPago;
import com.tiendaMuebles.tienda.model.Pedido;
import com.tiendaMuebles.tienda.model.Producto;
import com.tiendaMuebles.tienda.model.Usuario;
import com.tiendaMuebles.tienda.repository.DetallePedidoRepository;
import com.tiendaMuebles.tienda.repository.EstadoRepository;
import com.tiendaMuebles.tienda.repository.MetodoPagoRepository;
import com.tiendaMuebles.tienda.repository.PedidoRepository;
import com.tiendaMuebles.tienda.repository.ProductoRepository;
import com.tiendaMuebles.tienda.repository.UsuarioRepository;



@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EstadoRepository estadoRepository;

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<PedidoDTO> listar() {
        return pedidoRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public PedidoDTO buscarPorId(Integer id) {
        return convertirADTO(obtener(id));
    }

    // Lógica de negocio: el total se calcula acá, nunca lo manda el frontend
    @Transactional
    public PedidoDTO guardar(PedidoDTO dto) {
        if (dto.getDetalles() == null || dto.getDetalles().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El pedido debe tener al menos un producto");
        }
        Pedido pedido = new Pedido();
        pedido.setUsuario(buscarUsuario(dto.getId_usuario()));
        pedido.setEstado(buscarEstado(dto.getId_estado() != null ? dto.getId_estado() : 1)); // 1 = Pendiente
        pedido.setMetodoPago(buscarMetodoPago(dto.getId_metodo_pago()));
        pedido.setTotal(0);
        pedido = pedidoRepository.save(pedido);

        int total = 0;
        List<DetallePedido> detalles = new ArrayList<>();
        for (DetallePedidoDTO d : dto.getDetalles()) {
            if (d.getCantidad() == null || d.getCantidad() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor a 0");
            }
            if (d.getId_producto() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_producto es obligatorio");
            }
            Producto producto = productoRepository.findById(d.getId_producto()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado con id " + d.getId_producto()));
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setProducto(producto);
            detalle.setCantidad(d.getCantidad());
            detalle.setPrecio_unitario(producto.getPrecio());
            total += producto.getPrecio() * d.getCantidad();
            detalles.add(detalle);
        }
        detallePedidoRepository.saveAll(detalles);
        pedido.setTotal(total);
        return convertirADTO(pedidoRepository.save(pedido));
    }

    // Al actualizar solo se cambia el estado y el método de pago
    @Transactional
    public PedidoDTO actualizar(Integer id, PedidoDTO dto) {
        Pedido pedido = obtener(id);
        if (dto.getId_estado() != null) {
            pedido.setEstado(buscarEstado(dto.getId_estado()));
        }
        if (dto.getId_metodo_pago() != null) {
            pedido.setMetodoPago(buscarMetodoPago(dto.getId_metodo_pago()));
        }
        return convertirADTO(pedidoRepository.save(pedido));
    }

    @Transactional
    public void eliminar(Integer id) {
        Pedido pedido = obtener(id);
        detallePedidoRepository.deleteAll(detallePedidoRepository.findByPedido(pedido));
        pedidoRepository.delete(pedido);
    }

    private Pedido obtener(Integer id) {
        return pedidoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con id " + id));
    }

    private Usuario buscarUsuario(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_usuario es obligatorio");
        }
        return usuarioRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado con id " + id));
    }

    private Estado buscarEstado(Integer id) {
        return estadoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estado no encontrado con id " + id));
    }

    private MetodoPago buscarMetodoPago(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id_metodo_pago es obligatorio");
        }
        return metodoPagoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Metodo de pago no encontrado con id " + id));
    }

    private PedidoDTO convertirADTO(Pedido p) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId_pedido(p.getId_pedido());
        dto.setFecha(p.getFecha());
        dto.setTotal(p.getTotal());
        dto.setId_usuario(p.getUsuario().getId_usuario());
        dto.setId_estado(p.getEstado().getId_estado());
        dto.setId_metodo_pago(p.getMetodoPago().getId_metodo_pago());
        dto.setDetalles(detallePedidoRepository.findByPedido(p).stream().map(this::convertirDetalle).toList());
        return dto;
    }

    private DetallePedidoDTO convertirDetalle(DetallePedido d) {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        dto.setId_detalle_pedido(d.getId_detalle_pedido());
        dto.setCantidad(d.getCantidad());
        dto.setPrecio_unitario(d.getPrecio_unitario());
        dto.setId_pedido(d.getPedido().getId_pedido());
        dto.setId_producto(d.getProducto().getId_producto());
        return dto;
    }
}
