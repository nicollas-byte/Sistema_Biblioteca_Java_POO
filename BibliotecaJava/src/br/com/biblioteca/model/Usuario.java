package br.com.biblioteca.model;


public abstract class Usuario {


    private final int id;
    private String nome;
    private String email;

    protected Usuario(int id, String nome, String email) {
        this.id = id;
        setNome(nome);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }


    public abstract String getTipo();

    public abstract int getPrazoMaximoDias();



    public void setNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Nome obrigatório."
            );
        }

        this.nome = nome.trim();
    }

    public void setEmail(String email) {

        if (email == null ||
                !email.matches("^[^@ ]+@[^@ ]+[.][^@ ]+$")) {

            throw new IllegalArgumentException(
                    "E-mail inválido."
            );
        }

        this.email = email.trim();
    }



    @Override
    public String toString() {

        return getTipo()
                + " #" + id
                + " | " + nome
                + " | " + email
                + " | Prazo máximo: "
                + getPrazoMaximoDias()
                + " dias";
    }
}