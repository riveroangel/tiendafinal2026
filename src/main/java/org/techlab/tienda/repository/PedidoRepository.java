package org.techlab.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techlab.tienda.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}