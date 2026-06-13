package com.example.Spendy.repositorios;

// CORRECCIÓN: el archivo se llamaba "IMetodoPago.java" (le faltaba "Repositorio").
// El servicio MetodoPagoServicio intentaba inyectar "IMetodoPagoRepositorio" que no existía → NullPointerException.
import com.example.Spendy.modelos.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMetodoPagoRepositorio extends JpaRepository<MetodoPago, Integer> {}
