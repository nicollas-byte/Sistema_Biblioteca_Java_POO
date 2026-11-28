package br.com.biblioteca.ui;

import br.com.biblioteca.model.*;
import br.com.biblioteca.service.BibliotecaService;

import java.util.List;
import java.util.Scanner;

public class Menu {


    private final BibliotecaService bibliotecaService;
    private final Scanner scanner;


    public Menu(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
        this.scanner = new Scanner(System.in);
    }

    public Menu() {
        this(new BibliotecaService());
    }

    public void iniciar() {

        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> executarComSeguranca(this::menuAcervo);

                case 2 -> executarComSeguranca(this::menuUsuarios);

                case 3 -> executarComSeguranca(this::menuEmprestimos);

                case 0 -> {
                    System.out.println();
                    System.out.println("========================================");
                    System.out.println("      SISTEMA ENCERRADO COM SUCESSO");
                    System.out.println("========================================");
                }

                default -> System.out.println(
                        "\nOpção inválida. Tente novamente."
                );
            }

        } while (opcao != 0);
    }



    private void exibirMenuPrincipal() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          SISTEMA DE BIBLIOTECA");
        System.out.println("========================================");
        System.out.println("              MENU PRINCIPAL");
        System.out.println("----------------------------------------");
        System.out.println("[1] Gerenciar Acervo");
        System.out.println("[2] Gerenciar Usuários");
        System.out.println("[3] Gerenciar Empréstimos");
        System.out.println("[0] Sair do Sistema");
        System.out.println("========================================");
    }

    private void menuAcervo() {

        int opcao;

        do {
            System.out.println();
            System.out.println("========================================");
            System.out.println("          GERENCIAMENTO DO ACERVO");
            System.out.println("========================================");
            System.out.println("[1] Cadastrar Item");
            System.out.println("[2] Listar Itens");
            System.out.println("[3] Buscar Item");
            System.out.println("[4] Atualizar Item");
            System.out.println("[5] Excluir Item");
            System.out.println("[0] Voltar");
            System.out.println("========================================");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> executarComSeguranca(this::cadastrarItem);

                case 2 -> executarComSeguranca(this::listarItens);

                case 3 -> executarComSeguranca(this::buscarItem);

                case 4 -> executarComSeguranca(this::atualizarItem);

                case 5 -> executarComSeguranca(this::excluirItem);

                case 0 -> System.out.println(
                        "\nVoltando ao menu principal..."
                );

                default -> System.out.println(
                        "\nOpção inválida."
                );
            }

        } while (opcao != 0);
    }


    private void cadastrarItem() {

        System.out.println("\n========== CADASTRAR ITEM ==========");

        int tipo = selecionarTipoItem();

        if (tipo == 0) {
            return;
        }

        String titulo = lerTexto("Título: ");

        String detalhe = "";
        int numero = 0;

        switch (tipo) {

            case 1 -> {
                detalhe = lerTexto("Autor: ");
                numero = lerInteiro("Ano de publicação: ");
            }

            case 2 -> numero = lerInteiro("Edição: ");

            case 3 -> detalhe = lerTexto("Formato digital: ");
        }

        ItemAcervo item = bibliotecaService.cadastrarItem(
                tipo,
                titulo,
                detalhe,
                numero
        );

        System.out.println("\nItem cadastrado com sucesso!");
        System.out.println(item);
    }


    private void listarItens() {

        System.out.println("\n========== LISTA DO ACERVO ==========");

        List<ItemAcervo> itens = bibliotecaService.listarItens();

        if (itens.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }

        for (ItemAcervo item : itens) {
            System.out.println(item);
        }
    }


    private void buscarItem() {

        System.out.println("\n========== BUSCAR ITEM ==========");

        int id = lerInteiro("Digite o ID do item: ");

        ItemAcervo item = bibliotecaService.buscarItem(id);

        System.out.println("\nItem encontrado:");
        System.out.println(item);
    }


    private void atualizarItem() {

        System.out.println("\n========== ATUALIZAR ITEM ==========");

        int id = lerInteiro("Digite o ID do item: ");

        ItemAcervo item = bibliotecaService.buscarItem(id);

        System.out.println("\nDados atuais:");
        System.out.println(item);

        String titulo = lerTexto("Novo título: ");

        String detalhe = "";
        int numero = 0;

        if (item instanceof Livro) {

            detalhe = lerTexto("Novo autor: ");
            numero = lerInteiro("Novo ano: ");

        } else if (item instanceof Revista) {

            numero = lerInteiro("Nova edição: ");

        } else if (item instanceof MidiaDigital) {

            detalhe = lerTexto("Novo formato: ");
        }

        bibliotecaService.atualizarItem(
                id,
                titulo,
                detalhe,
                numero
        );

        System.out.println("\nItem atualizado com sucesso!");
    }


    private void excluirItem() {

        System.out.println("\n========== EXCLUIR ITEM ==========");

        int id = lerInteiro("Digite o ID do item: ");

        ItemAcervo item = bibliotecaService.buscarItem(id);

        System.out.println(item);

        if (confirmar("Deseja realmente excluir este item?")) {

            bibliotecaService.excluirItem(id);

            System.out.println("\nItem excluído com sucesso!");

        } else {

            System.out.println("\nExclusão cancelada.");
        }
    }


    private int selecionarTipoItem() {

        System.out.println();
        System.out.println("[1] Livro");
        System.out.println("[2] Revista");
        System.out.println("[3] Mídia Digital");
        System.out.println("[0] Cancelar");

        int tipo = lerInteiro("Escolha o tipo: ");

        if (tipo < 0 || tipo > 3) {
            throw new IllegalArgumentException(
                    "Tipo de item inválido."
            );
        }

        return tipo;
    }


    private void menuUsuarios() {

        int opcao;

        do {
            System.out.println();
            System.out.println("========================================");
            System.out.println("        GERENCIAMENTO DE USUÁRIOS");
            System.out.println("========================================");
            System.out.println("[1] Cadastrar Usuário");
            System.out.println("[2] Listar Usuários");
            System.out.println("[3] Buscar Usuário");
            System.out.println("[4] Atualizar Usuário");
            System.out.println("[5] Excluir Usuário");
            System.out.println("[0] Voltar");
            System.out.println("========================================");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> executarComSeguranca(this::cadastrarUsuario);

                case 2 -> executarComSeguranca(this::listarUsuarios);

                case 3 -> executarComSeguranca(this::buscarUsuario);

                case 4 -> executarComSeguranca(this::atualizarUsuario);

                case 5 -> executarComSeguranca(this::excluirUsuario);

                case 0 -> System.out.println(
                        "\nVoltando ao menu principal..."
                );

                default -> System.out.println(
                        "\nOpção inválida."
                );
            }

        } while (opcao != 0);
    }


    private void cadastrarUsuario() {

        System.out.println("\n========== CADASTRAR USUÁRIO ==========");

        int tipo = selecionarTipoUsuario();

        if (tipo == 0) {
            return;
        }

        String nome = lerTexto("Nome: ");
        String email = lerTexto("E-mail: ");

        Usuario usuario = bibliotecaService.cadastrarUsuario(
                nome,
                email,
                tipo
        );

        System.out.println("\nUsuário cadastrado com sucesso!");
        System.out.println(usuario);
    }

    private void listarUsuarios() {

        System.out.println("\n========== LISTA DE USUÁRIOS ==========");

        List<Usuario> usuarios = bibliotecaService.listarUsuarios();

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    private void buscarUsuario() {

        System.out.println("\n========== BUSCAR USUÁRIO ==========");

        int id = lerInteiro("Digite o ID do usuário: ");

        Usuario usuario = bibliotecaService.buscarUsuario(id);

        System.out.println("\nUsuário encontrado:");
        System.out.println(usuario);
    }


    private void atualizarUsuario() {

        System.out.println("\n========== ATUALIZAR USUÁRIO ==========");

        int id = lerInteiro("Digite o ID do usuário: ");

        Usuario usuario = bibliotecaService.buscarUsuario(id);

        System.out.println("\nDados atuais:");
        System.out.println(usuario);

        String nome = lerTexto("Novo nome: ");
        String email = lerTexto("Novo e-mail: ");

        int tipo;

        if (usuario instanceof Aluno) {

            tipo = 1;

        } else if (usuario instanceof Professor) {

            tipo = 2;

        } else {

            tipo = 3;
        }

        bibliotecaService.atualizarUsuario(
                id,
                nome,
                email,
                tipo
        );

        System.out.println("\nUsuário atualizado com sucesso!");
    }

    private void excluirUsuario() {

        System.out.println("\n========== EXCLUIR USUÁRIO ==========");

        int id = lerInteiro("Digite o ID do usuário: ");

        Usuario usuario = bibliotecaService.buscarUsuario(id);

        System.out.println(usuario);

        if (confirmar("Deseja realmente excluir este usuário?")) {

            bibliotecaService.excluirUsuario(id);

            System.out.println("\nUsuário excluído com sucesso!");

        } else {

            System.out.println("\nExclusão cancelada.");
        }
    }


    private int selecionarTipoUsuario() {

        System.out.println();
        System.out.println("[1] Aluno");
        System.out.println("[2] Professor");
        System.out.println("[3] Comunidade");
        System.out.println("[0] Cancelar");

        int tipo = lerInteiro("Escolha o tipo: ");

        if (tipo < 0 || tipo > 3) {
            throw new IllegalArgumentException(
                    "Tipo de usuário inválido."
            );
        }

        return tipo;
    }


    private void menuEmprestimos() {

        int opcao;

        do {
            System.out.println();
            System.out.println("========================================");
            System.out.println("       GERENCIAMENTO DE EMPRÉSTIMOS");
            System.out.println("========================================");
            System.out.println("[1] Realizar Empréstimo");
            System.out.println("[2] Listar Empréstimos");
            System.out.println("[3] Buscar Empréstimo");
            System.out.println("[4] Devolver Item");
            System.out.println("[5] Consultar Multa");
            System.out.println("[0] Voltar");
            System.out.println("========================================");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> executarComSeguranca(this::realizarEmprestimo);

                case 2 -> executarComSeguranca(this::listarEmprestimos);

                case 3 -> executarComSeguranca(this::buscarEmprestimo);

                case 4 -> executarComSeguranca(this::devolverItem);

                case 5 -> executarComSeguranca(this::consultarMulta);

                case 0 -> System.out.println(
                        "\nVoltando ao menu principal..."
                );

                default -> System.out.println(
                        "\nOpção inválida."
                );
            }

        } while (opcao != 0);
    }


    private void realizarEmprestimo() {

        System.out.println("\n========== REALIZAR EMPRÉSTIMO ==========");

        int itemId = lerInteiro("ID do item: ");
        int usuarioId = lerInteiro("ID do usuário: ");
        int dias = lerInteiro("Quantidade de dias: ");

        Emprestimo emprestimo = bibliotecaService.emprestar(
                itemId,
                usuarioId,
                dias
        );

        System.out.println("\nEmpréstimo realizado com sucesso!");
        System.out.println(emprestimo);
    }


    private void listarEmprestimos() {

        System.out.println("\n========== LISTA DE EMPRÉSTIMOS ==========");

        List<Emprestimo> emprestimos =
                bibliotecaService.listarEmprestimos();

        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
            return;
        }

        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }


    private void buscarEmprestimo() {

        System.out.println("\n========== BUSCAR EMPRÉSTIMO ==========");

        int id = lerInteiro("Digite o ID do empréstimo: ");

        Emprestimo emprestimo =
                bibliotecaService.buscarEmprestimo(id);

        System.out.println("\nEmpréstimo encontrado:");
        System.out.println(emprestimo);
    }


    private void devolverItem() {

        System.out.println("\n========== DEVOLVER ITEM ==========");

        int id = lerInteiro("Digite o ID do empréstimo: ");

        Emprestimo emprestimo =
                bibliotecaService.buscarEmprestimo(id);

        System.out.println(emprestimo);

        if (!confirmar("Confirmar devolução?")) {
            System.out.println("\nDevolução cancelada.");
            return;
        }

        double multa = bibliotecaService.devolver(id);

        System.out.println("\nDevolução realizada com sucesso!");

        if (multa > 0) {

            System.out.printf(
                    "Multa por atraso: R$ %.2f%n",
                    multa
            );

        } else {

            System.out.println("Nenhuma multa aplicada.");
        }
    }


    private void consultarMulta() {

        System.out.println("\n========== CONSULTAR MULTA ==========");

        int id = lerInteiro("Digite o ID do empréstimo: ");

        double multa = bibliotecaService.multaAtual(id);

        System.out.printf(
                "\nValor da multa: R$ %.2f%n",
                multa
        );
    }


    private int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Entrada inválida! Digite um número inteiro."
                );
            }
        }
    }


    private String lerTexto(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println(
                    "Este campo não pode ficar vazio."
            );
        }
    }

    private boolean confirmar(String mensagem) {

        while (true) {

            String resposta = lerTexto(
                    mensagem + " (S/N): "
            );

            if (resposta.equalsIgnoreCase("S")) {
                return true;
            }

            if (resposta.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println(
                    "Resposta inválida! Digite S ou N."
            );
        }
    }


    private void executarComSeguranca(Runnable operacao) {

        try {

            operacao.run();

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println();
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}