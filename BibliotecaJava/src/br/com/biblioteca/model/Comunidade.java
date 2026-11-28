package br.com.biblioteca.model;

public class Comunidade extends Usuario {



    private static final int PRAZO_MAXIMO_DIAS = 7;


    public Comunidade(int id, String nome, String email) {
        super(id, nome, email);
    }



    @Override
    public String getTipo() {
        return "Comunidade";
    }


    @Override
    public int getPrazoMaximoDias() {
        return PRAZO_MAXIMO_DIAS;
    }

    @Override
    public String toString() {

        return "================================\n"
                + "       MEMBRO DA COMUNIDADE\n"
                + "================================\n"
                + "ID: " + getId() + "\n"
                + "Nome: " + getNome() + "\n"
                + "E-mail: " + getEmail() + "\n"
                + "Categoria: " + getTipo() + "\n"
                + "Prazo máximo: " + getPrazoMaximoDias() + " dias\n"
                + "================================";
    }
}