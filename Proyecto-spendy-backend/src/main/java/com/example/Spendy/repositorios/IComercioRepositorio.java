package com.example.Spendy.repositorios;

import com.example.Spendy.modelos.Comercio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IComercioRepositorio extends JpaRepository<Comercio, Integer> {}
