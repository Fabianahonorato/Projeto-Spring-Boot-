package br.com.fucturaN.biblioteca.models;

import br.com.fucturaN.biblioteca.enums.Edicao;
import jakarta.persistence.*;

@Entity
public class Livro {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String autor;
    private String texto;

    private Edicao edicao;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public Livro() {
    }

    public Livro(Integer id, String autor, Categoria categoria, String texto, Edicao edicao, String nome) {
        this.id = id;
        this.autor = autor;
        this.categoria = categoria;
        this.texto = texto;
        this.edicao = edicao;
        this.nome = nome;

    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTexto() {
        return texto;
    }

    public String getAutor() {
        return autor;
    }

    public Edicao getEdicao() {
        return edicao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public void setEdicao(Edicao edicao) {
        this.edicao = edicao;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
