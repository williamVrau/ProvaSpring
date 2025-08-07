package com.example.Prova.Spring.DTO;

import com.example.Prova.Spring.Entities.Comentario;
import com.example.Prova.Spring.Entities.Curtida;

public class CurtidaResponseDTO {
    private String nomeUsuario;
    private Integer idPostagem;


    public CurtidaResponseDTO(Curtida curtida){
        this.nomeUsuario = curtida.getAutor().getNome();
        this.idPostagem = curtida.getPostagem().getPostagemId();
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }


    public Integer getIdPostagem() {
        return idPostagem;
    }
}
