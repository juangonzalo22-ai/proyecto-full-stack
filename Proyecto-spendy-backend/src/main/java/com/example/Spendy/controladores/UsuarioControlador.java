package com.example.Spendy.controladores;

import com.example.Spendy.modelos.Usuario;
import com.example.Spendy.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spendyapi/v1/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio servicio;

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Usuario datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_usuario(datos));
    }

    @GetMapping
    public ResponseEntity<?> listarTodo() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_Usuarios());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Usuario datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.actualizar_usuario(id, datos));
    }
}
