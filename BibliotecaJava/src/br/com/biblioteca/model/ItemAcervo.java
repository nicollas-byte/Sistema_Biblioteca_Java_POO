package br.com.biblioteca.model;

public abstract class ItemAcervo {

    private final int id;
    private String titulo;
    private boolean disponivel = true;

    protected ItemAcervo(int id, String titulo) {
        this.id = id;
        setTitulo(titulo);
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setTitulo(String titulo) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório.");
        }

        this.titulo = titulo.trim();
    }

    public void setDisponivel(boolean valor) {
        disponivel = valor;
    }

    public abstract String getTipo();

    public abstract String getDetalhes();

    @Override
    public String toString() {

        return getTipo()
                + " #" + id
                + " | " + titulo
                + " | " + getDetalhes()
                + " | " + (disponivel ? "Disponível" : "Emprestado");
    }
}