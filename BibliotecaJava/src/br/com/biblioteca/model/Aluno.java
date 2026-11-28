package br.com.biblioteca.model;

public class Aluno extends Usuario {

    private static final int PRAZO_MAXIMO_DIAS = 14;


    public Aluno(int id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }


    @Override
    public int getPrazoMaximoDias() {
        return PRAZO_MAXIMO_DIAS;
    }


    @Override
    public String toString() {
        return "================================\n" +
                "           ALUNO\n" +
                "================================\n" +
                "ID: " + getId() + "\n" +
                "Nome: " + getNome() + "\n" +
                "E-mail: " + getEmail() + "\n" +
                "Categoria: " + getTipo() + "\n" +
                "Prazo máximo: " + getPrazoMaximoDias() + " dias\n" +
                "================================";
    }
}