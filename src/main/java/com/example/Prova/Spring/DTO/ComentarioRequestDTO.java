package com.example.Prova.Spring.DTO;

import jakarta.persistence.criteria.CriteriaBuilder;

public class PostagemRequestDTO {
    private Integer idUsuario;
    private Integer idPostagem;
    private String content;


    public Integer getIdUsuario() {
        return idUsuario;
    }

    public Integer getIdPostagem() {
        return idPostagem;
    }

    public String getContent() {
        return content;
    }
}
