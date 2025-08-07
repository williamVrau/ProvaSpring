package com.example.Prova.Spring.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer comentarioId;
    private String content;
    private LocalDate dataCriacao;
    @ManyToOne()
    @JoinColumn(name = "autor")
    @JsonIgnore()
    private Usuario autor;
    @ManyToOne()
    @JoinColumn(name = "postagem")
    @JsonIgnore()
    private Postagem postagem;


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getId() {
        return comentarioId;
    }

    public void setId(Integer id) {
        this.comentarioId = id;
    }

    public Postagem getPostagem() {
        return postagem;
    }

    public void setPostagem(Postagem postagem) {
        this.postagem = postagem;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
