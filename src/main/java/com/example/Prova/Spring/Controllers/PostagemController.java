package com.example.Prova.Spring.Controllers;

import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Entities.Usuario;
import com.example.Prova.Spring.Repositories.RepositoriePostagem;
import com.example.Prova.Spring.Repositories.RepositorieUsuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class PostagemController {
    private final RepositorieUsuario repositorieUsuario;
    private final RepositoriePostagem repositoriePostagem;

    public PostagemController(RepositorieUsuario repositorieUsuario, RepositoriePostagem repositoriePostagem) {
        this.repositorieUsuario = repositorieUsuario;
        this.repositoriePostagem = repositoriePostagem;
    }

    @PostMapping("/Postagems/{idUsuario}")
    public Postagem publicarPostagem (@RequestBody Postagem novaPostagem, @PathVariable Integer idUsuario){
        novaPostagem.setAutor(this.repositorieUsuario.findById(idUsuario).get());
        this.repositoriePostagem.save(novaPostagem);
        return novaPostagem;
    }
    @GetMapping("/Postagems")
    public List<Postagem> listarPostagems (){
        return this.repositoriePostagem.findAll();
    }
    @GetMapping("/Postagems/{idPostagem}")
    public Postagem listarPostagem (@PathVariable Integer idPostagem){
        return this.repositoriePostagem.findById(idPostagem).get();
    }
    @GetMapping("/Usuarios/{idUsuario}/postagens")
    public List<Postagem> listarPostagensUsu (@PathVariable Integer idUsuario){
        Usuario usuario = this.repositorieUsuario.findById(idUsuario).get();
        List<Postagem> postagens = usuario.getPostagems();
        return postagens;
    }

}
