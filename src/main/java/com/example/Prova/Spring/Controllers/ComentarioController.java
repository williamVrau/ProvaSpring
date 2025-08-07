package com.example.Prova.Spring.Controllers;

import com.example.Prova.Spring.DTO.ComentarioRequestDTO;
import com.example.Prova.Spring.DTO.ComentarioResponseDTO;
import com.example.Prova.Spring.Entities.Comentario;
import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Repositories.RepositorieComentario;
import com.example.Prova.Spring.Repositories.RepositoriePostagem;
import com.example.Prova.Spring.Repositories.RepositorieUsuario;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class ComentarioController {
    private final RepositoriePostagem repositoriePostagem;
    private final RepositorieUsuario repositorieUsuario;
    private final RepositorieComentario repositorieComentario;

    public ComentarioController(RepositoriePostagem repositoriePostagem, RepositorieUsuario repositorieUsuario, RepositorieComentario repositorieComentario) {
        this.repositoriePostagem = repositoriePostagem;
        this.repositorieUsuario = repositorieUsuario;
        this.repositorieComentario = repositorieComentario;
    }

    @PostMapping("/Comentarios")
    public ComentarioResponseDTO publicarComentario (@RequestBody ComentarioRequestDTO comentario){
        Comentario comentarioNovo = new Comentario();
        comentarioNovo.setAutor(this.repositorieUsuario.findById(comentario.getIdUsuario()).get());
        comentarioNovo.setPostagem(this.repositoriePostagem.findById(comentario.getIdPostagem()).get());
        comentarioNovo.setContent(comentario.getContent());
        comentarioNovo.setDataCriacao(comentario.getDataCriacao());
        this.repositorieComentario.save(comentarioNovo);
        ComentarioResponseDTO resposta = new ComentarioResponseDTO(comentarioNovo);
        return resposta;
    }

    @GetMapping("/Postagens/{idPostagem}/Comentarios")
    public List<ComentarioResponseDTO> listarComentario(@PathVariable Integer idPostagem){
        Postagem post = this.repositoriePostagem.findById(idPostagem).get();
        List<ComentarioResponseDTO> lista = new ArrayList<>();
        for (Comentario i :post.getComentarios()){
            ComentarioResponseDTO comentarioPostagem = new ComentarioResponseDTO(i);
            lista.add(comentarioPostagem);
        }
        return lista;
    }




}
