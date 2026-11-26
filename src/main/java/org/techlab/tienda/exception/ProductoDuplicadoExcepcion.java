package org.techlab.tienda.exception;

public class ProductoDuplicadoExcepcion extends RuntimeException{
    public ProductoDuplicadoExcepcion(String mensaje){
        super(mensaje);
    }
}
