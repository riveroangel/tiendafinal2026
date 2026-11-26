package org.techlab.tienda.util;

import org.techlab.tienda.exception.StockInsuficienteExcepcion;

import java.math.BigDecimal;


public class Validador {
    // validacion de datos de producto
    // estos metodos se lanzan una excepcion si el dato es invalido
    //no retorna nada
    public static void validarNombre(String nombre) {
        //un nombre vacio no representa un producto
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("el nombre del producto No puede ser vacio");
        }
    }
    public static void validarPrecio(BigDecimal precio) {
        // que no sea negativo
        //aceptamos 0
        if (precio == null) {
            throw new IllegalArgumentException("el precio del producto es obligatorio");
        }
        // compareTo devuelve negativo si precio < 0
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo");
        }
    }
    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new StockInsuficienteExcepcion("el stock del producto no puede ser negativo");
        }
    }
    public static void validarCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("el categoria del producto no puede ser vacio");
        }
    }

}
