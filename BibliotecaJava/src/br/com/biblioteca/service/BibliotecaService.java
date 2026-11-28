package br.com.biblioteca.service;

import br.com.biblioteca.model.*;
import br.com.biblioteca.repository.Repositorio;

import java.time.LocalDate;
import java.util.List;

public class BibliotecaService {


    private final Repositorio<ItemAcervo> itens =
            new Repositorio<>(ItemAcervo::getId);

    private final Repositorio<Usuario> usuarios =
            new Repositorio<>(Usuario::getId);

    private final Repositorio<Emprestimo> emprestimos =
            new Repositorio<>(Emprestimo::getId);


    private int proximoItem = 1;
    private int proximoUsuario = 1;
    private int proximoEmprestimo = 1;

    private static final double MULTA_POR_DIA = 2.0;


    public ItemAcervo cadastrarItem(
            int tipo,
            String titulo,
            String detalhe,
            int numero
    ) {

        ItemAcervo item = switch (tipo) {

            case 1 -> new Livro(
                    proximoItem,
                    titulo,
                    detalhe,
                    numero
            );

            case 2 -> new Revista(
                    proximoItem,
                    titulo,
                    numero
            );

            case 3 -> new MidiaDigital(
                    proximoItem,
                    titulo,
                    detalhe
            );

            default -> throw new IllegalArgumentException(
                    "Tipo de item inválido."
            );
        };

        itens.salvar(item);
        proximoItem++;

        return item;
    }


    public List<ItemAcervo> listarItens() {
        return itens.listar();
    }



    public ItemAcervo buscarItem(int id) {

        ItemAcervo item = itens.buscar(id);

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item não encontrado."
            );
        }

        return item;
    }


    public void atualizarItem(
            int id,
            String titulo,
            String detalhe,
            int numero
    ) {

        ItemAcervo atual = buscarItem(id);

        ItemAcervo validado;

        if (atual instanceof Livro) {

            validado = new Livro(
                    id,
                    titulo,
                    detalhe,
                    numero
            );

        } else if (atual instanceof Revista) {

            validado = new Revista(
                    id,
                    titulo,
                    numero
            );

        } else {

            validado = new MidiaDigital(
                    id,
                    titulo,
                    detalhe
            );
        }

        atual.setTitulo(validado.getTitulo());

        if (atual instanceof Livro livro
                && validado instanceof Livro novoLivro) {

            livro.setAutor(novoLivro.getAutor());
            livro.setAno(novoLivro.getAno());

        } else if (atual instanceof Revista revista
                && validado instanceof Revista novaRevista) {

            revista.setEdicao(novaRevista.getEdicao());

        } else if (atual instanceof MidiaDigital midia
                && validado instanceof MidiaDigital novaMidia) {

            midia.setFormato(novaMidia.getFormato());
        }
    }


    public void excluirItem(int id) {

        buscarItem(id);

        boolean possuiHistorico = emprestimos.listar()
                .stream()
                .anyMatch(emprestimo ->
                        emprestimo.getLivro().getId() == id
                );

        if (possuiHistorico) {

            throw new IllegalArgumentException(
                    "Item com histórico de empréstimo não pode ser excluído."
            );
        }

        itens.excluir(id);
    }


    private Usuario criarUsuario(
            int id,
            String nome,
            String email,
            int tipo
    ) {

        return switch (tipo) {

            case 1 -> new Aluno(
                    id,
                    nome,
                    email
            );

            case 2 -> new Professor(
                    id,
                    nome,
                    email
            );

            case 3 -> new Comunidade(
                    id,
                    nome,
                    email
            );

            default -> throw new IllegalArgumentException(
                    "Tipo de usuário inválido."
            );
        };
    }


    public Usuario cadastrarUsuario(
            String nome,
            String email,
            int tipo
    ) {

        Usuario usuario = criarUsuario(
                proximoUsuario,
                nome,
                email,
                tipo
        );

        usuarios.salvar(usuario);
        proximoUsuario++;

        return usuario;
    }



    public List<Usuario> listarUsuarios() {
        return usuarios.listar();
    }



    public Usuario buscarUsuario(int id) {

        Usuario usuario = usuarios.buscar(id);

        if (usuario == null) {

            throw new IllegalArgumentException(
                    "Usuário não encontrado."
            );
        }

        return usuario;
    }



    public void atualizarUsuario(
            int id,
            String nome,
            String email,
            int tipo
    ) {

        Usuario atual = buscarUsuario(id);

        int tipoAtual;

        if (atual instanceof Aluno) {

            tipoAtual = 1;

        } else if (atual instanceof Professor) {

            tipoAtual = 2;

        } else {

            tipoAtual = 3;
        }

        if (tipo != tipoAtual) {

            throw new IllegalArgumentException(
                    "Não é permitido alterar a categoria do usuário."
            );
        }

        Usuario validado = criarUsuario(
                id,
                nome,
                email,
                tipo
        );

        atual.setNome(validado.getNome());
        atual.setEmail(validado.getEmail());
    }


    public void excluirUsuario(int id) {

        buscarUsuario(id);

        boolean possuiHistorico = emprestimos.listar()
                .stream()
                .anyMatch(emprestimo ->
                        emprestimo.getUsuario().getId() == id
                );

        if (possuiHistorico) {

            throw new IllegalArgumentException(
                    "Usuário com histórico de empréstimo não pode ser excluído."
            );
        }

        usuarios.excluir(id);
    }


    public Emprestimo emprestar(
            int itemId,
            int usuarioId,
            int dias
    ) {

        ItemAcervo item = buscarItem(itemId);
        Usuario usuario = buscarUsuario(usuarioId);

        int prazoMaximo = usuario.getPrazoMaximoDias();

        if (dias <= 0 || dias > prazoMaximo) {

            throw new IllegalArgumentException(
                    "Prazo permitido para "
                            + usuario.getTipo()
                            + ": 1 a "
                            + prazoMaximo
                            + " dias."
            );
        }

        if (!item.isDisponivel()) {

            throw new IllegalArgumentException(
                    "Item indisponível para empréstimo."
            );
        }

        Emprestimo emprestimo = new Emprestimo(
                proximoEmprestimo,
                item,
                usuario,
                LocalDate.now(),
                dias
        );

        emprestimos.salvar(emprestimo);

        proximoEmprestimo++;

        item.setDisponivel(false);

        return emprestimo;
    }


    public List<Emprestimo> listarEmprestimos() {
        return emprestimos.listar();
    }


    public Emprestimo buscarEmprestimo(int id) {

        Emprestimo emprestimo = emprestimos.buscar(id);

        if (emprestimo == null) {

            throw new IllegalArgumentException(
                    "Empréstimo não encontrado."
            );
        }

        return emprestimo;
    }


    public double devolver(int id) {

        Emprestimo emprestimo = buscarEmprestimo(id);

        return emprestimo.devolver(
                LocalDate.now(),
                MULTA_POR_DIA
        );
    }



    public double multaAtual(int id) {

        Emprestimo emprestimo = buscarEmprestimo(id);

        return emprestimo.calcularMulta(
                LocalDate.now(),
                MULTA_POR_DIA
        );
    }
}
