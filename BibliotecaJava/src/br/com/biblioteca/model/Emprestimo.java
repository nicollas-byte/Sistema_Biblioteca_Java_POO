package br.com.biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    private final int id;
    private final ItemAcervo livro;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate prazo;

    private LocalDate devolucao;
    private double multaPaga;

    public Emprestimo(
            int id,
            ItemAcervo livro,
            Usuario usuario,
            LocalDate dataEmprestimo,
            int dias
    ) {
        this.id = id;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.prazo = dataEmprestimo.plusDays(dias);
    }

    public int getId() {
        return id;
    }

    public ItemAcervo getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public boolean isAtivo() {
        return devolucao == null;
    }

    public double calcularMulta(LocalDate data, double valorDia) {

        LocalDate referencia = devolucao == null
                ? data
                : devolucao;

        return Math.max(
                0,
                ChronoUnit.DAYS.between(prazo, referencia)
        ) * valorDia;
    }

    public double devolver(LocalDate data, double valorDia) {

        if (!isAtivo()) {
            throw new IllegalArgumentException(
                    "Empréstimo já devolvido."
            );
        }

        if (data.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException(
                    "Data inválida."
            );
        }

        devolucao = data;

        multaPaga = calcularMulta(data, valorDia);

        livro.setDisponivel(true);

        return multaPaga;
    }

    @Override
    public String toString() {

        return String.format(
                "Empréstimo #%d | Livro: %s (#%d) | Usuário: %s (#%d) | Retirada: %s | Prazo: %s | %s",
                id,
                livro.getTitulo(),
                livro.getId(),
                usuario.getNome(),
                usuario.getId(),
                dataEmprestimo,
                prazo,
                isAtivo()
                        ? "ATIVO"
                        : "Devolvido em " + devolucao
                        + " | Multa: R$ "
                        + String.format("%.2f", multaPaga)
        );
    }
}