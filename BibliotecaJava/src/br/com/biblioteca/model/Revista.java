package br.com.biblioteca.model;

public class Revista extends ItemAcervo {


    private int edicao;


    // Recebe as informações da revista e inicializa os atributos
    public Revista(int id, String titulo, int edicao) {
        super(id, titulo);
        setEdicao(edicao);
    }


    // Retorna o número da edição da revista
    public int getEdicao() {
        return edicao;
    }



    // Atualiza a edição e verifica se o número informado é válido
    public void setEdicao(int edicao) {

        if (edicao <= 0) {
            throw new IllegalArgumentException("Edição inválida.");
        }

        this.edicao = edicao;
    }


    // Identifica o tipo de item cadastrado no acervo
    @Override
    public String getTipo() {
        return "Revista";
    }

    // Retorna as informações específicas da revista
    @Override
    public String getDetalhes() {
        return "Edição " + edicao;
    }
}
