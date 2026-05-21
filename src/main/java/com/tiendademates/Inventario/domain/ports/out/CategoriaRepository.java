package com.tiendademates.Inventario.domain.ports.out;

import com.tiendademates.Inventario.domain.entities.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {

    Categoria guardarCategoria(Categoria categoria); // el ID dentro dentro del objeto DTO decide si crear o modificar

    //Buscar categoria por ID, retorno un Optional con categoria, y recibo un ID
    Optional<Categoria> buscarCategoriaPorId(Long idCategoria);

    //Buscar categoria por nombre, recibo un string y retorno una lista en caso de coincidir con otras categorias
    List<Categoria> buscarCategoriaPorNombre(String nombreCategoria);

    //Listar todas las categorias, retorno una lista simplemente
    List<Categoria> listarCategorias();

    //Eliminar, no retorno nada
    void eliminarCategoria(Long id);

}
