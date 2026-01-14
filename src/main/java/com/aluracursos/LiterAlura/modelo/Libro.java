package com.aluracursos.LiterAlura.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "libros")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String idioma;
    private Integer numeroDescargas;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Libro() {}

    // ===== SETTERS PARA JSON =====

    @JsonAlias("title")
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @JsonAlias("authors")
    public void setAutores(List<Autor> autores) {
        if (autores != null && !autores.isEmpty()) {
            this.autor = autores.get(0); // SOLO EL PRIMER AUTOR
        }
    }

    @JsonAlias("languages")
    public void setIdioma(List<String> idiomas) {
        if (idiomas != null && !idiomas.isEmpty()) {
            this.idioma = idiomas.get(0);
        }
    }

    @JsonAlias("download_count")
    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    // ===== GETTERS =====

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }
    public String getIdioma() { return idioma; }
    public Integer getNumeroDescargas() { return numeroDescargas; }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
