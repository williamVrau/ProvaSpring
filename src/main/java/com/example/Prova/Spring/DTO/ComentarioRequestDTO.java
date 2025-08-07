package com.example.Prova.Spring.DTO;

public class ComentarioRequestDTO {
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
