package org.techlab.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techlab.tienda.model.Producto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // ¿Ya existe un producto con ese nombre? (sin distinguir mayúsculas)
    boolean existsByNombreIgnoreCase(String nombre);

    // Igual, pero ignorando al producto con ese id: sirve al editar,
    // para que un producto pueda conservar su propio nombre.

    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);

    List<Producto> findByStockLessThan(int stock);

    List<Producto> findByCategoriaNombreIgnoreCase(String nombreCategoria);

    List<Producto> findByNombreContainingIgnoreCase(String texto);

    List<Producto> findByPrecioBetween(BigDecimal min, BigDecimal max);
}
