package org.techlab.tienda.exception;

public class StockInsuficienteExcepcion extends RuntimeException {
    public StockInsuficienteExcepcion(String mensaje) {
        super(mensaje);
    }
}
