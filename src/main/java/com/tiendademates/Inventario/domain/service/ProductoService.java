package com.tiendademates.Inventario.domain.service;

import com.tiendademates.Inventario.domain.entities.Producto;
import com.tiendademates.Inventario.domain.ports.in.productoUseCase;
import com.tiendademates.Inventario.domain.ports.out.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService implements productoUseCase {

    //Inyeccion de dependencia
    private final ProductoRepository productoRepo;


    @Override
    public Producto crearProducto(Producto producto) {
        return null;
    }

    @Override
    public Producto buscarProducto(Long idProducto) {
        return null;
    }

    @Override
    public List<Producto> listarProductos() {
        return List.of();
    }

    @Override
    public List<Producto> listarConStockBajo() {
        return List.of();
    }

    @Override
    public Producto modificarProducto(Long idProducto, Producto producto) {
        return null;
    }

    @Override
    public void eliminarProducto(Long id) {

    }
}
