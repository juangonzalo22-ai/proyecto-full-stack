package com.example.Spendy.servicios;

import com.example.Spendy.modelos.Categoria;
import com.example.Spendy.repositorios.ICategoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class CategoriaServicio {

    @Autowired
    private ICategoriaRepositorio repositorio;

    public Categoria guardar_categoria(Categoria datos) {
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre de la categoría es obligatorio");
        }
        return repositorio.save(datos);
    }

    public List<Categoria> listar_categoria() {
        return repositorio.findAll();
    }
}
