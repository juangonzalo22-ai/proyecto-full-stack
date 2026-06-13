package com.example.Spendy.servicios;

import com.example.Spendy.modelos.Usuario;
import com.example.Spendy.repositorios.IUsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class UsuarioServicio {

    @Autowired
    private IUsuarioRepositorio repositorio;

    public Usuario guardar_usuario(Usuario datos) {
        if (datos.getNombres() == null || datos.getNombres().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (datos.getDocumento() == null || datos.getDocumento().length() < 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El documento no es válido");
        }
        return repositorio.save(datos);
    }

    public List<Usuario> listar_Usuarios() {
        return repositorio.findAll();
    }

    public Usuario actualizar_usuario(Integer id, Usuario datos) {
        Usuario existente = repositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        // Solo se actualizan los campos editables — no se toca correo ni documento (son únicos e identificadores)
        if (datos.getNombres() != null && !datos.getNombres().isBlank())
            existente.setNombres(datos.getNombres());
        if (datos.getTelefono() != null && !datos.getTelefono().isBlank())
            existente.setTelefono(datos.getTelefono());
        if (datos.getContrasena() != null && !datos.getContrasena().isBlank())
            existente.setContrasena(datos.getContrasena());
        if (datos.getEdad() != null)
            existente.setEdad(datos.getEdad());
        if (datos.getSalario() != null)
            existente.setSalario(datos.getSalario());
        if (datos.getGenero() != null)
            existente.setGenero(datos.getGenero());
        if (datos.getTipoDocumento() != null)
            existente.setTipoDocumento(datos.getTipoDocumento());

        return repositorio.save(existente);
    }
}
