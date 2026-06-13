package com.example.Spendy.servicios;

import com.example.Spendy.modelos.Comercio;
import com.example.Spendy.repositorios.IComercioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ComercioServicio {

    @Autowired
    private IComercioRepositorio repositorio;

    public Comercio guardar_comercio(Comercio datos) {
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del comercio es obligatorio");
        }
        if (datos.getNit() == null || datos.getNit().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El NIT no es válido");
        }
        return repositorio.save(datos);
    }

    public List<Comercio> listar_Comercio() {
        return repositorio.findAll();
    }
}
