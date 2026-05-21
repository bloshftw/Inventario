package com.tiendademates.Inventario.domain.service;

import com.tiendademates.Inventario.domain.entities.Categoria;
import com.tiendademates.Inventario.domain.ports.in.categoriaUseCase;

import java.util.List;

public class CategoriaService implements categoriaUseCase {


    @Override
    public Categoria crearCategoria(Categoria categoria) {
        return null;
    }

    @Override
    public Categoria buscarCategoriaPorId(Long id) {
        return null;
    }

    @Override
    public Categoria buscarCategoriaPorNombre(String nombre) {
        return null;
    }

    @Override
    public List<Categoria> listarCategorias() {
        return List.of();
    }

    @Override
    public Categoria modificarCategoria(Long id, Categoria categoria) {
        return null;
    }

    @Override
    public void eliminarCategoria(Long id) {

    }
}
