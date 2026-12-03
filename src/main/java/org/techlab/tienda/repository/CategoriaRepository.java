package org.techlab.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techlab.tienda.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombreIgnoreCase(String nombre);

}
