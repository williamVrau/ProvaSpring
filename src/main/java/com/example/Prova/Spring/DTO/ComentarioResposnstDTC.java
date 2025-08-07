package com.example.Prova.Spring.DTO;

import com.example.Prova.Spring.Entities.Comentario;
import com.example.Prova.Spring.Entities.Postagem;
import com.example.Prova.Spring.Entities.Usuario;

public class ComentarioResposnstDTC {
    private String nomeUsuario;
    private Integer idPostagem;
    private String content;

    public ComentarioResposnstDTC(Postagem postagem, Comentario comentario, Usuario usuario) {
        this.idPostagem = postagem.getId();
        this.content = comentario.getContent();
        this.nomeUsuario = usuario.getNome();

    }
}
