package com.example.Prova.Spring.Repositories;

import com.example.Prova.Spring.Entities.Postagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoriePostagem extends JpaRepository<Postagem,Integer> {
}
