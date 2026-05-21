package com.tiendademates.Inventario.domain.ports.in;

import com.tiendademates.Inventario.domain.entities.Producto;

import java.util.List;

public interface productoUseCase {

    //Los casos de uso de la entidad

    Producto crearProducto(Producto producto);
    Producto buscarProducto(Long idProducto);
    List<Producto> listarProductos();
    List<Producto> listarConStockBajo();
    Producto modificarProducto (Long idProducto, Producto producto);
    void eliminarProducto(Long id);


}
