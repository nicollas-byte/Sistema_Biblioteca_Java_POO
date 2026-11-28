# Sistema de Gestão de Biblioteca — Java 17+

Projeto de Programação Orientada a Objetos para IntelliJ IDEA.

## Execução
Abra a pasta `BibliotecaJava` no IntelliJ IDEA, configure JDK 17 ou superior, marque `src` como **Sources Root** se necessário e execute `br.com.biblioteca.Main`.

## Recursos
- CRUD do acervo: livros, revistas e mídias digitais.
- CRUD de usuários: alunos, professores e comunidade.
- Empréstimos, devoluções, disponibilidade e multa de R$ 2,00 por dia de atraso.
- Prazo máximo por categoria: aluno 14 dias, professor 30 dias, comunidade 7 dias (regras demonstrativas).
- Herança: `ItemAcervo` -> `Livro`, `Revista`, `MidiaDigital`; `Usuario` -> `Aluno`, `Professor`, `Comunidade`.
- Polimorfismo: `getTipo`, `getDetalhes` e `getPrazoMaximoDias`.
- Encapsulamento, abstração e repositório genérico.

## Observações
Os dados ficam em memória e desaparecem ao fechar o programa. Para preservar histórico, não é permitido excluir itens ou usuários que participaram de empréstimos. A categoria de um usuário não pode ser alterada após o cadastro; nome e e-mail podem ser atualizados.
