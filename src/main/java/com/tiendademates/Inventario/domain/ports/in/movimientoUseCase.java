package com.tiendademates.Inventario.domain.ports.in;

import com.tiendademates.Inventario.domain.entities.Movimiento;
import com.tiendademates.Inventario.domain.entities.Producto;

import java.time.LocalDate;
import java.util.List;

public interface movimientoUseCase {

    Movimiento registrarEntrada(Producto producto, Integer cantidad, String motivo);
    Movimiento registrarSalida(Producto producto, Integer cantidad, String motivo);
    List<Movimiento> listarMovimientosPorRangoDeFechas(LocalDate inicio, LocalDate fin);
    List<Movimiento> listarMovimientosPorProducto(Long idProducto);

}
