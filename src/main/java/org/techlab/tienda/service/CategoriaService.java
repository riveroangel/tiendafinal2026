package org.techlab.tienda.service;

import org.springframework.stereotype.Service;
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
        return categoriaRepository.save(categoria);
    }
}
