package com.example.Prova.Spring.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Curtida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer curtidaId;
    @ManyToOne()
    @JoinColumn(name = "autor")
    @JsonIgnore()
    private Usuario autor;
    @ManyToOne()
    @JoinColumn(name = "postagem")
    @JsonIgnore()
    private Postagem postagem;


    public Integer getId() {
        return curtidaId;
    }

    public void setId(Integer id) {
        this.curtidaId = id;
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
}
