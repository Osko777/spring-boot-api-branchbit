package com.examen.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PRODUCTOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CODE", nullable = false, unique = true, length = 10)
    private String code;

    @Column(name = "UPC", length = 255)
    private String upc;

    @Column(name = "NOMBRE", length = 255)
    private String nombre;

    @Lob
    @Column(name = "IMAGEN")
    private byte[] imagen;

    @Column(name = "IMAGEN_TIPO")
    private String imagenTipo;

    @Column(name = "PRECIO")
    private Double precio;
}