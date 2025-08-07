package com.example.Prova.Spring.DTO;

import java.time.LocalDate;

public class ComentarioRequestDTO {
    private Integer idUsuario;
    private Integer idPostagem;
    private String content;
    private LocalDate dataCriacao;

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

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
