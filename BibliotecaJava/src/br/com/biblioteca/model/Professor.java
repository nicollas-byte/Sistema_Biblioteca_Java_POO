package br.com.biblioteca.model;


public class Professor extends Usuario {
    private static final int PRAZO_MAXIMO_DIAS = 30;

    public Professor(int id, String nome, String email) {
        super(id, nome, email);
    }



    @Override
    public String getTipo() {
        return "Professor";
    }


    @Override
    public int getPrazoMaximoDias() {
        return PRAZO_MAXIMO_DIAS;
    }


    @Override
    public String toString() {

        return "================================\n"
                + "           PROFESSOR\n"
                + "================================\n"
                + "ID: " + getId() + "\n"
                + "Nome: " + getNome() + "\n"
                + "E-mail: " + getEmail() + "\n"
                + "Categoria: " + getTipo() + "\n"
                + "Prazo máximo: " + getPrazoMaximoDias() + " dias\n"
                + "================================";
    }
}