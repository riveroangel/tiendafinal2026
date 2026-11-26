package org.techlab.tienda.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.techlab.tienda.model.Producto;
import org.techlab.tienda.service.ProductoService;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping ("/api/v1/productos")//prefijo comun para todas las rutas de este controlador
//@CrossOrigin(origins = "http://127.0.0.1:5501")
public class ProductoController {
    private final ProductoService productoService;

    // Inyección por constructor. Con un único constructor, @Autowired es
    // opcional (el PDF lo muestra con @Autowired; ambas versiones funcionan).
    public ProductoController(ProductoService productoService)
    {
        this.productoService = productoService;
    }

    // GET /productos -> devuelve la lista de productos
    @GetMapping
    public ResponseEntity <List<Producto>> listar(){

        return ResponseEntity.ok(productoService.listarTodos());
    }
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCatgeoria(@PathVariable String categoria){
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria));
    }
    //obtener , GET /productos/{id} --> devuelve producto id
    @GetMapping("/{id}")
    public ResponseEntity <Producto> obtener (@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarPorId(id));//200
    }
    //crear
    @PostMapping
    public ResponseEntity <Producto> crear (@RequestBody Producto producto){
        Producto nuevo = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
    //actualizar
    @PutMapping("/{id}")// ->actualiza un producto existente
    public ResponseEntity<Producto> actualizar(@PathVariable Long id,@RequestBody Producto datos){
        return ResponseEntity.ok(productoService.actualizar(id, datos));//200
    }
   @DeleteMapping("/{id}")
    public ResponseEntity<Producto> eliminar(@PathVariable Long id){
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();//204
   }
    // GET /productos/stock-bajo
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Producto>> stockBajo() {
        return ResponseEntity.ok(productoService.listarStockBajo());
    }

    // GET /productos?nombre=cafe
    @GetMapping(params = "nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
    }
    // GET /productos?min=5000&max=20000
    @GetMapping(params = {"min", "max"})
    public ResponseEntity<List<Producto>> buscarPorPrecio(@RequestParam BigDecimal min,
                                                          @RequestParam BigDecimal max) {
        return ResponseEntity.ok(productoService.buscarPorPrecio(min, max));
    }
}
