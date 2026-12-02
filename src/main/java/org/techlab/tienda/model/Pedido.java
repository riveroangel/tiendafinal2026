package org.techlab.tienda.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

// evito los setter y getter @Getter @Setter lombok
@Getter
@Setter
@NoArgsConstructor //crea constructor vacio
@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) //restricciones para evitar pedido incompleto
    private LocalDate fecha;

    @Column (nullable = false)//restricciones para evitar pedido incompleto
    private LocalTime hora;

    @Column (nullable = false,precision = 10,scale = 2)//restricciones para evitar pedido incompleto
    private BigDecimal total;
    // Constructor vacío: lo necesita JPA

}
