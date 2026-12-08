package org.acme.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity                      // Esta clase representa una tabla
@Table(name = "productos")   // Nombre de la tabla en la BD
public class Producto {
    @Id                                                   // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // La BD genera el ID (autoincremental)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Column(nullable = false)
    private BigDecimal precio;   // BigDecimal es lo correcto para dinero

    private Integer stock;

    public Producto() {
    }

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
