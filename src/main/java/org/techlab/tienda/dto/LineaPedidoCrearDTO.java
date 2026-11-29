package org.techlab.tienda.dto;
//Un record es una forma especial de declarar una clase cuyo objetivo
// principal es transportar datos.
//Además, sus campos son private final: no podemos modificarlos después de construir el objeto.
public record LineaPedidoCrearDTO(Long productoId,
                                  Integer cantidad) {
}
