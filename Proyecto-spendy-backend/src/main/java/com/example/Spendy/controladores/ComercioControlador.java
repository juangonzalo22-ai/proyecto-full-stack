package com.example.Spendy.controladores;

import com.example.Spendy.modelos.Comercio;
import com.example.Spendy.servicios.ComercioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spendyapi/v1/comercios")
public class ComercioControlador {

    @Autowired
    private ComercioServicio servicio;

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Comercio datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.guardar_comercio(datos));
    }

    @GetMapping
    public ResponseEntity<?> listarTodo() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.listar_Comercio());
    }
}
