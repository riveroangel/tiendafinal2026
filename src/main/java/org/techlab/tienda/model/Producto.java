package org.techlab.tienda.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Producto {
    @Id //marca la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int stock;
    private BigDecimal precio;

    //    private String categoria;

    @ManyToOne //indica que es clave foranea
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public Producto(String nombre, int stock, BigDecimal precio, Categoria categoria) {
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
        this.categoria = categoria;
    }
    //Constructor vacio: necesita JPA para crear los objetos al leer la base
    public Producto() {}

    public Long getId() {

        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {

        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {

        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public BigDecimal getPrecio()
    {
        return precio;
    }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return String.format("ID: %d |Nombre: %-15s |Stock:%3d |Precio: %.2f",
                id, nombre,stock, precio.doubleValue());
    }
    public void mostrar() {
        System.out.println(this);
    }
}