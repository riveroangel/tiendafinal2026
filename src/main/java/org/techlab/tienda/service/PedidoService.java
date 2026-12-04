package org.techlab.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.techlab.tienda.exception.StockInsuficienteExcepcion;
import org.techlab.tienda.model.*;
import org.techlab.tienda.dto.PedidoCrearDTO;
import org.techlab.tienda.dto.LineaPedidoCrearDTO;
import org.techlab.tienda.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final LineaPedidoRepository lineaPedidoRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ProductoRepository productoRepository,
            LineaPedidoRepository lineaPedidoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.lineaPedidoRepository = lineaPedidoRepository;
    }

    @Transactional
    public Pedido crearPedido(PedidoCrearDTO dto) {

        if (dto == null || dto.lineas() == null || dto.lineas().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener productos");
        }

        Pedido pedido = new Pedido();

        pedido.setFecha(LocalDate.now());
        pedido.setHora(LocalTime.now());

        BigDecimal total = BigDecimal.ZERO;

        List<LineaDePedido> lineas = new ArrayList<>();

        for (LineaPedidoCrearDTO lineaDTO : dto.lineas()) {

             //validar la linea
            if (lineaDTO == null){
                throw new IllegalArgumentException(
                        "La linea de pedido no puede ser nula"
                );
            }
            //Validar el ID del producto
            if (lineaDTO.productoId() == null || lineaDTO.productoId()<=0){
               throw new IllegalArgumentException(
                       "El id del producto deber ser valido"
               );
            }
            //Validar la cantidad
            if (lineaDTO.cantidad()== null || lineaDTO.cantidad()<=0){
                throw new IllegalArgumentException(
                        "La cantidad debe ser mayor a cero"
                );
            }


            Producto producto = productoRepository.findById(lineaDTO.productoId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Producto inexistente"));

            // Comprobar stock disponible
            if (producto.getStock() < lineaDTO.cantidad()) {
                throw new StockInsuficienteExcepcion(
                        "Stock insuficiente para: " + producto.getNombre());
            }

            // Descontar stock
            producto.setStock(producto.getStock() - lineaDTO.cantidad());

            // Calcular subtotal
            BigDecimal subtotal = producto.getPrecio()
                    .multiply(BigDecimal.valueOf(lineaDTO.cantidad()));

            total = total.add(subtotal);

            // Crear línea del pedido
            LineaDePedido linea = new LineaDePedido();

            linea.setProducto(producto);
            linea.setCantidad(lineaDTO.cantidad());
            linea.setPrecioUnitario(producto.getPrecio());

            lineas.add(linea);
        }

        // Guardar total del pedido
        pedido.setTotal(total);

        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        // Asociar las líneas al pedido
        for (LineaDePedido linea : lineas) {

            linea.setPedido(pedidoGuardado);
        }

        lineaPedidoRepository.saveAll(lineas);

        return pedidoGuardado;
    }
}