package org.techlab.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techlab.tienda.model.LineaDePedido;

import java.util.List;

public interface LineaPedidoRepository extends JpaRepository<LineaDePedido, Long> {

    // Busca todas las líneas de un pedido.
    List<LineaDePedido> findByPedidoId(Long pedidoId);

    // Comprueba si un pedido tiene líneas asociadas.
    boolean existsByPedidoId(Long pedidoId);

}