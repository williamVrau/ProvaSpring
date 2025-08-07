package com.example.Prova.Spring.Repositories;

import com.example.Prova.Spring.Entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorieUsuario extends JpaRepository<Usuario,Integer> {
}
