package com.example.Spendy.controladores;

import com.example.Spendy.modelos.Categoria;
import com.example.Spendy.servicios.CategoriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spendyapi/v1/categorias")
public class CategoriaControlador {

    @Autowired
    private CategoriaServicio servicio;

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Categoria datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_categoria(datos));
    }

    @GetMapping
    public ResponseEntity<?> listarTodo() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_categoria());
    }
}
