package com.tiendademates.Inventario.domain.ports.out;

import com.tiendademates.Inventario.domain.entities.Movimiento;
import com.tiendademates.Inventario.domain.entities.Producto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MovimientoRepository {

    // Persiste un movimiento — el service decide si es entrada o salida
    Movimiento guardarMovimiento(Movimiento movimiento);

    //Listar movimientos por rango de fechas, se debe hacer una consulta personalizada segun base de datos
    List<Movimiento> listarMovimientosPorRangoDeFechas(LocalDate inicio, LocalDate fin);

    //Listar movimientos por producto, se retorna una lista de movimientos, y se recibe por parametro dicho producto
    List<Movimiento> listarMovimientosPorProducto(Long idProducto);

}
