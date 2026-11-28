package br.com.biblioteca.model;

public class MidiaDigital extends ItemAcervo {

    private String formato;

    public MidiaDigital(int id, String titulo, String formato) {
        super(id, titulo);
        setFormato(formato);
    }


    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {

        if (formato == null || formato.isBlank()) {
            throw new IllegalArgumentException("Formato obrigatório.");
        }

        this.formato = formato.trim();
    }


    @Override
    public String getTipo() {
        return "Mídia digital";
    }


    @Override
    public String getDetalhes() {
        return "Formato: " + formato;
    }
}