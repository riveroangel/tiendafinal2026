package org.techlab.tienda.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //Atiende a todos los controladores
public class GlobalExceptionHandler {
// si alguno metodo lanza productoNoEncontradoException, se executa este
@ExceptionHandler(ProductoNoEncontradoExcepcion.class)
    public ResponseEntity<String> MensajeNoEncontrado(ProductoNoEncontradoExcepcion excepcion){
    System.out.println(excepcion.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(excepcion.getMessage());//404
}
@ExceptionHandler (StockInsuficienteExcepcion.class)
    public ResponseEntity<String> manejarStockInvalido(StockInsuficienteExcepcion excepcion){
    System.out.println(excepcion.getMessage());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(excepcion.getMessage());//400
}
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarDatoInvalido(IllegalArgumentException excepcion) {
        return ResponseEntity.badRequest().body(excepcion.getMessage());
    }


}
