package com.example.Spendy.servicios;

// CORRECCIÓN: este archivo estaba completamente vacío en el proyecto original.
// Sin él, el controlador MetodoPagoControlador no podía inyectar el servicio → error al arrancar.

import com.example.Spendy.modelos.MetodoPago;
import com.example.Spendy.repositorios.IMetodoPagoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class MetodoPagoServicio {

    @Autowired
    private IMetodoPagoRepositorio repositorio;

    public MetodoPago guardar(MetodoPago datos) {
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del método de pago es obligatorio");
        }
        return repositorio.save(datos);
    }

    public List<MetodoPago> listar() {
        return repositorio.findAll();
    }
}
