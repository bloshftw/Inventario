package com.tiendademates.Inventario.domain.ports.out;

import com.tiendademates.Inventario.domain.entities.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {

    //Crear un producto, de la infraestructura, se necesitaria guardar el producto en base de datos, sheets, lo que corresponda.
    Producto guardarProducto (Producto producto);

    //Buscar un producto, se necesitaria corroborar que el id del producto exista en x base de datos
    Optional<Producto> buscarProductoPorId(Long id);

    //Listar productos, se debe traer todos los productos existentes en x base de datos
    List<Producto> listarProductos();

    //Por eficiencia, se hace una consulta personalizada para listar unicamente stock bajo, ya que pense en reutilizar la funcion de "listarproductos", y filtrar en sistema, pero eso conllevaria listar todos los productos, y luego filtrarlos en sistema
    List<Producto> listarProductosConStockBajo();

    //Se necesita modificar un producto existente
    Producto editarProducto(Long id, Producto producto);

    //No se retorna nada para eliminar un producto
    void eliminarProducto(Long id);

    //Buscar producto por ID verificando existencia
    boolean existePorId(Long id);

}
