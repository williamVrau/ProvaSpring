package com.example.Prova.Spring.Controllers;

import com.example.Prova.Spring.DTO.ComentarioRequestDTO;
import com.example.Prova.Spring.DTO.ComentarioResposnstDTC;
import com.example.Prova.Spring.Entities.Comentario;
import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Entities.Usuario;
import com.example.Prova.Spring.Repositories.RepositorieComentario;
import com.example.Prova.Spring.Repositories.RepositoriePostagem;
import com.example.Prova.Spring.Repositories.RepositorieUsuario;
import org.springframework.web.bind.annotation.*;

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
    public ComentarioResposnstDTC publicarComentario (@RequestBody ComentarioRequestDTO comentario){
        Comentario comentarioNovo = new Comentario();
        comentarioNovo.setAutor(this.repositorieUsuario.findById(comentario.getIdUsuario()).get());
        Usuario user = this.repositorieUsuario.findById(comentario.getIdUsuario()).get();
        comentarioNovo.setPostagem(this.repositoriePostagem.findById(comentario.getIdPostagem()).get());
        Postagem post = this.repositoriePostagem.findById(comentario.getIdPostagem()).get();
        comentarioNovo.setContent(comentario.getContent());
        this.repositorieComentario.save(comentarioNovo);
        ComentarioResposnstDTC resposta = new ComentarioResposnstDTC(post,comentarioNovo,user);
        return resposta;
    }


}
