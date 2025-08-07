package com.example.Prova.Spring.Controllers;

import com.example.Prova.Spring.DTO.ComentarioResponseDTO;
import com.example.Prova.Spring.DTO.CurtidaRequestDTO;
import com.example.Prova.Spring.DTO.CurtidaResponseDTO;
import com.example.Prova.Spring.Entities.Comentario;
import com.example.Prova.Spring.Entities.Curtida;
import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Repositories.RepositorieCurtida;
import com.example.Prova.Spring.Repositories.RepositoriePostagem;
import com.example.Prova.Spring.Repositories.RepositorieUsuario;
import jakarta.persistence.Entity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class CurtidaController {
    private final RepositorieUsuario repositorieUsuario;
    private final RepositoriePostagem repositoriePostagem;
    private final RepositorieCurtida repositorieCurtida;

    public CurtidaController(RepositorieUsuario repositorieUsuario, RepositoriePostagem repositoriePostagem, RepositorieCurtida repositorieCurtida) {
        this.repositorieUsuario = repositorieUsuario;
        this.repositoriePostagem = repositoriePostagem;
        this.repositorieCurtida = repositorieCurtida;
    }

    @PostMapping("/Curtida")
    public CurtidaResponseDTO curtir (@RequestBody CurtidaRequestDTO curtida){
        Curtida postCuritida = new Curtida();
        postCuritida.setAutor(this.repositorieUsuario.findById(curtida.getIdUsuario()).get());
        postCuritida.setPostagem(this.repositoriePostagem.findById(curtida.getIdPostagem()).get());
        this.repositorieCurtida.save(postCuritida);
        CurtidaResponseDTO retorno = new CurtidaResponseDTO(postCuritida);
        return retorno;
    }
    @GetMapping("/Postagens/{idPostagem}/Curtidas")
    public List<CurtidaResponseDTO> listarComentario(@PathVariable Integer idPostagem){
        Postagem post = this.repositoriePostagem.findById(idPostagem).get();
        List<CurtidaResponseDTO> lista = new ArrayList<>();
        for (Curtida i :post.getCurtidas()){
            CurtidaResponseDTO curtidaPostagem = new CurtidaResponseDTO(i);
            lista.add(curtidaPostagem);
        }
        return lista;
    }
}
