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
@Table(name = "linea_pedido")
public class LineaDePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne //Muchas líneas pueden pertenecer a un mismo pedido.
    @JoinColumn(name = "pedido_id",nullable = false)
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_id",nullable = false)//Un producto puede aparecer en muchas líneas de distintos pedidos.
    private Producto producto;

    @Column (nullable = false)
    private int cantidad;
    // Precio del producto en el momento de la compra. Se guarda aparte porque
    // el precio del producto puede cambiar después y el pedido no debe cambiar.
    @Column (nullable = false,precision = 10,scale = 2)
    private BigDecimal precioUnitario;


}
