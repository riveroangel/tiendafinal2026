package org.techlab.tienda.dto;
import java.util.List;
//utilizamos record asi nos ahorramos de escribir
//record ya nos crea
//Java genera automáticamente:
//- Constructor.
//- Métodos de acceso.
//- equals().
//- hashCode().
//- toString().
//Además, sus campos son private final: no podemos modificarlos después de construir el objeto.
public record PedidoCreateDTO(
        List<LineaPedidoCreateDTO> lineas
) {
}