package com.example.Prova.Spring.Entities;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer usuarioId;
    private String nome;
    private String email;
    private LocalDate dataCadastro;

    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL)
    private List<Postagem> postagems = new ArrayList<>();
    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL)
    private List<Comentario> comentarios = new ArrayList<>();
    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL)
    private List<Curtida> curtidas = new ArrayList<>();

    public Integer getId() {
        return usuarioId;
    }

    public void setId(Integer id) {
        this.usuarioId = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public List<Postagem> getPostagems() {
        return postagems;
    }

    public void setPostagems(List<Postagem> postagems) {
        this.postagems = postagems;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }

    public List<Curtida> getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(List<Curtida> curtidas) {
        this.curtidas = curtidas;
    }
}
