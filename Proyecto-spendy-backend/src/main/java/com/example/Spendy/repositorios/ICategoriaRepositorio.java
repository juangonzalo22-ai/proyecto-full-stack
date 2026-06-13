package com.example.Spendy.repositorios;

import com.example.Spendy.modelos.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICategoriaRepositorio extends JpaRepository<Categoria, Integer> {}
