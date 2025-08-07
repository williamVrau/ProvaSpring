package com.example.Prova.Spring.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Postagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer PostagemId;
    private String content;
    private LocalDate dataCriacao;

    @OneToMany(mappedBy = "postagem",cascade = CascadeType.ALL)
    private List<Curtida> curtidas = new ArrayList<>();

    @OneToMany(mappedBy = "postagem",cascade = CascadeType.ALL)
    private List<Comentario> comentarios = new ArrayList<>();

    @ManyToOne()
        @JoinColumn(name = "autor")
    @JsonIgnore()
    private Usuario autor;


    public Integer getPostagemId() {
        return PostagemId;
    }

    public void setPostagemId(Integer postagemId) {
        PostagemId = postagemId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public List<Curtida> getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(List<Curtida> curtidas) {
        this.curtidas = curtidas;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
}
