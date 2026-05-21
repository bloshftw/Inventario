package com.tiendademates.Inventario.domain.entities;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor @NoArgsConstructor @Getter @Setter
public class Producto {
    private String nombre;
    private String descripcion;
    private Categoria categoria;
    private Double precio;
    private Integer stock;
    private Integer stockMinimo;
    private LocalDateTime fechaCreacion;
    private Boolean activo;

}
