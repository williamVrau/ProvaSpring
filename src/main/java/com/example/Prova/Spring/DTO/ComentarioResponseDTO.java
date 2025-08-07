package com.example.Prova.Spring.DTO;

import com.example.Prova.Spring.Entities.Comentario;

public class ComentarioResponseDTO {
    private String nomeUsuario;
    private Integer idPostagem;
    private String content;


    public ComentarioResponseDTO(Comentario comentario){
        this.nomeUsuario = comentario.getAutor().getNome();
        this.idPostagem = comentario.getPostagem().getPostagemId();
        this.content = comentario.getContent();
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public String getContent() {
        return content;
    }

    public Integer getIdPostagem() {
        return idPostagem;
    }
}
