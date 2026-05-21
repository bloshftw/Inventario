package com.tiendademates.Inventario.domain.service;

import com.tiendademates.Inventario.domain.entities.Movimiento;
import com.tiendademates.Inventario.domain.entities.Producto;
import com.tiendademates.Inventario.domain.ports.in.movimientoUseCase;

import java.time.LocalDate;
import java.util.List;

public class MovimientoService implements movimientoUseCase {
    @Override
    public Movimiento registrarEntrada(Producto producto, Integer cantidad, String motivo) {
        return null;
    }

    @Override
    public Movimiento registrarSalida(Producto producto, Integer cantidad, String motivo) {
        return null;
    }

    @Override
    public List<Movimiento> listarMovimientosPorRangoDeFechas(LocalDate inicio, LocalDate fin) {
        return List.of();
    }

    @Override
    public List<Movimiento> listarMovimientosPorProducto(Long idProducto) {
        return List.of();
    }
}
