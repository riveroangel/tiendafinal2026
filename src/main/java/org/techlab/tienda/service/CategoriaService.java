package org.techlab.tienda.service;

import org.springframework.stereotype.Service;
import org.techlab.tienda.exception.CategoriaDuplicadaExcepcion;
import org.techlab.tienda.model.Categoria;
import org.techlab.tienda.repository.CategoriaRepository;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    public CategoriaService(CategoriaRepository categoriaRepository)
    {
        this.categoriaRepository = categoriaRepository;
    }
    //GET /categorias
    public List<Categoria> listarTodos()
    {
        return categoriaRepository.findAll();
    }
    // POST: guardar una categoría
    public Categoria guardar(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoria es obligatorio");
        }

        //validamos que la categoria no exista
        if (categoriaRepository.existsByNombreIgnoreCase(categoria.getNombre())) {
            throw new CategoriaDuplicadaExcepcion("Ya existe una categoria con ese nombre " + categoria.getNombre());
        }
        return categoriaRepository.save(categoria);
    }
}
