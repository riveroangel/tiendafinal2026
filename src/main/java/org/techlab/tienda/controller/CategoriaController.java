package org.techlab.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.techlab.tienda.model.Categoria;
import org.techlab.tienda.repository.CategoriaRepository;
import org.techlab.tienda.service.CategoriaService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService ;
    public CategoriaController(CategoriaService categoriaService)

    {
        this.categoriaService = categoriaService;
    }
    // GET /categorias -> devuelve la lista de categorías ([{id, nombre}, ...])
    // Si no hay categorías devuelve [] con código 200.
    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {

        return ResponseEntity.ok(categoriaService.listarTodos());//200
    }
}
