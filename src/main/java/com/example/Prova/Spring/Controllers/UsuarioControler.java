package com.example.Prova.Spring.Controllers;

import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Entities.Usuario;
import com.example.Prova.Spring.Repositories.RepositorieUsuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Usuarios")
public class UsuarioControler {
    private final RepositorieUsuario repositorieUsuario;

    public UsuarioControler(RepositorieUsuario repositorieUsuario) {
        this.repositorieUsuario = repositorieUsuario;
    }

    @GetMapping
    public List<Usuario> listarUsuarios (){
        return this.repositorieUsuario.findAll();
    }
    @GetMapping("/{idUsuario}")
    public Usuario listarUsuario (@PathVariable Integer idUsuario){
        return this.repositorieUsuario.findById(idUsuario).get();

    }
    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario novo){
        return this.repositorieUsuario.save(novo);
    }
    @DeleteMapping("/{idUsuario}")
    public Usuario deletarUsuario (@PathVariable Integer idUsuario){
        Usuario user = this.repositorieUsuario.findById(idUsuario).get();
        this.repositorieUsuario.deleteById(idUsuario);
        return user;
    }
    @PutMapping("/{idUsuario}")
    public Usuario editarUsuario (@PathVariable Integer idUsuario,@RequestBody Usuario alterar){
        Usuario user = this.repositorieUsuario.findById(idUsuario).get();
        user.setNome(alterar.getNome());
        user.setEmail(alterar.getEmail());
        this.repositorieUsuario.save(user);
        return user;
    }



}
