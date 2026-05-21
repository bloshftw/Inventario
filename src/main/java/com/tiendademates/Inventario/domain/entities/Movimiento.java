package com.tiendademates.Inventario.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movimiento {
    private Long id;
    private Producto producto;
    private TipoMovimiento tipo; // enum ENTRADA/SALIDA
    private Integer cantidad;
    private String motivo;
    private LocalDateTime fecha;
}
