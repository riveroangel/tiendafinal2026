package org.techlab.tienda.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

// Una línea del pedido: un producto con su cantidad.
// Igual que Producto -> Categoria, usa @ManyToOne: muchas líneas pueden
// pertenecer al mismo pedido y muchas líneas pueden apuntar al mismo producto.
@Getter
@Setter
@NoArgsConstructor
@Entity
public class LineaDePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;
    private int cantidad;
    // Precio del producto en el momento de la compra. Se guarda aparte porque
    // el precio del producto puede cambiar después y el pedido no debe cambiar.
    private BigDecimal precioUnitario;


}
