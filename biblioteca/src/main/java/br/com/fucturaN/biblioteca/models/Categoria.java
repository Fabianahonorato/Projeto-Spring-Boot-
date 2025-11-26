package br.com.fucturaN.biblioteca.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Categoria {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String  nome;
    private String descricao;

    @OneToMany(mappedBy = "categoria")
    private List<Livro> livros = new ArrayList<>();


    public Categoria() {
    }

    public Categoria(Integer id, String descricao, String nome) {
        this.id = id;
        this.descricao = descricao;
        this.nome = nome;

    }

    public List<Livro> getLivros() {
        return  livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}
