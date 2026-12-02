package org.techlab.tienda.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.techlab.tienda.model.Categoria;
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
    // POST /api/v1/categorias -> crear una categoría
    @PostMapping
    public ResponseEntity<Categoria> crear(@RequestBody Categoria categoria) {

        Categoria nueva = categoriaService.guardar(categoria);

        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }
}
