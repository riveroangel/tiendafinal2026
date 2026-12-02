package org.techlab.tienda.service;

import org.springframework.stereotype.Service;
import org.techlab.tienda.exception.ProductoDuplicadoExcepcion;
import org.techlab.tienda.repository.CategoriaRepository;
import org.techlab.tienda.repository.ProductoRepository;
import org.techlab.tienda.exception.ProductoNoEncontradoExcepcion;
import org.techlab.tienda.model.Categoria;
import org.techlab.tienda.model.Producto;
import org.techlab.tienda.util.Validador;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
// entendiendo que es una inyeccion
// en ProductoService esta la logica de negocio
@Service
public class ProductoService {
      //declara que necesitamos un productoRepository and a categoriaRepository
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

 // el constructor recibe ese repositorio
    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        // guardamos la dependencia para utilizarla dentro de la clase
        //la dependencia
        // ProductoController (recibe ProductoService)
        // --> ProductoService (recibe ProductoRepository)
        // --> ProductoRepository (accede a los datos)
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // Devuelve todos los productos registrados.GET /productos
    public List<Producto> listarTodos()
    {
        return productoRepository.findAll();
    }

    // Busca un producto por su identificador; si no existe,
    // informa que no fue encontrado.
    //GET /productos/{id}
    public Producto buscarPorId(Long id) {
        Optional<Producto> resultado = productoRepository.findById(id);
        if (resultado.isEmpty()) {
            throw new ProductoNoEncontradoExcepcion("No existe el producto con el id: " + id);
        }
        return resultado.get();
    }

    // Valida los datos, reemplaza el ID recibido
    // y asocia la categoría existente antes de guardar.
    public Producto guardar(Producto producto) {
        Validador.validarNombre(producto.getNombre());
        Validador.validarPrecio(producto.getPrecio());
        Validador.validarStock(producto.getStock());
        // Regla de negocio: no puede haber dos productos con el mismo nombre (409)
        if (productoRepository.existsByNombreIgnoreCase(producto.getNombre())) {
            throw new ProductoDuplicadoExcepcion("Ya existe un producto con el nombre " + producto.getNombre());
        }
        // El ID lo genera la base de datos.
        // null hace que Spring Data lo trate
        // como una entidad nueva y evita que intente hacer merge sobre el id 0.

        producto.setId(null);

        producto.setCategoria(obtenerCategoria(producto));
        return productoRepository.save(producto);
    }
    // Actualiza los campos de un producto existente después de validar los nuevos datos.
    public Producto actualizar(Long id, Producto datos) {

        Producto producto = buscarPorId(id);
        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());
        // El nombre puede repetirse solo si es el del mismo producto
        if (productoRepository.existsByNombreIgnoreCaseAndIdNot(datos.getNombre(), id)) {
            throw new ProductoDuplicadoExcepcion("Ya existe un producto con el nombre " + datos.getNombre());
        }
        // Se modifica la entidad encontrada para conservar
        // su ID y actualizar ese registro.
        producto.setNombre(datos.getNombre());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setCategoria(obtenerCategoria(datos));
        // Como producto ya tiene un id existente, save() hace un UPDATE
        return productoRepository.save(producto);
    }

    // Elimina el producto; primero lo busca para detectar si el ID no existe.
    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }

    // Devuelve los productos cuya categoría coincide con el nombre indicado, sin distinguir mayúsculas.
    public List<Producto> listarPorCategoria(String categoria) {
        return productoRepository.findByCategoriaNombreIgnoreCase(categoria);
    }

    // Busca la categoría por ID y devuelve la entidad persistida asociada al producto.
    private Categoria obtenerCategoria(Producto producto) {
        if (producto.getCategoria() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        Long idCategoria = producto.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoría con id " + idCategoria);
        }
        return resultado.get();
    }
    // GET /productos/stock-bajo  (menos de 5 unidades)
    public List<Producto> listarStockBajo() {
        return productoRepository.findByStockLessThan(5);
    }
    // GET /productos?nombre=cafe
    public List<Producto> buscarPorNombre(String texto) {
        return productoRepository.findByNombreContainingIgnoreCase(texto);
    }
    public List<Producto> buscarPorPrecio(BigDecimal min, BigDecimal max) {
        return productoRepository.findByPrecioBetween(min, max);
    }
}
