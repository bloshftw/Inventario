package com.tiendademates.Inventario.domain.ports.in;

import com.tiendademates.Inventario.domain.entities.Categoria;

import java.util.List;

public interface categoriaUseCase {

    Categoria crearCategoria(Categoria categoria);
    Categoria buscarCategoriaPorId(Long id);
    Categoria buscarCategoriaPorNombre(String nombre);
    List<Categoria> listarCategorias();
    Categoria modificarCategoria(Long id, Categoria categoria);
    void eliminarCategoria(Long id);

}
