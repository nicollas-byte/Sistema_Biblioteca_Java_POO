package br.com.biblioteca.model;

import java.time.LocalDate;

public class Livro extends ItemAcervo {


    private String autor;
    private int ano;

    public Livro(int id, String titulo, String autor, int ano) {
        super(id, titulo);
        setAutor(autor);
        setAno(ano);
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public void setAutor(String autor) {

        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor obrigatório.");
        }

        this.autor = autor.trim();
    }

    public void setAno(int ano) {

        if (ano < 1450 || ano > LocalDate.now().getYear() + 1) {
            throw new IllegalArgumentException("Ano inválido.");
        }

        this.ano = ano;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public String getDetalhes() {
        return autor + " | " + ano;
    }
}
