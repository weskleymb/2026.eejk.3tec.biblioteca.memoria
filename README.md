# Sistema de Biblioteca

Projeto 03 da disciplina — sistema em console para gerenciar itens de uma
biblioteca (livros, revistas e jornais), aplicando os mesmos conceitos de
POO trabalhados no projeto Agenda (herança, interface, classe abstrata,
encapsulamento e coleções).

## Requisitos

- JDK 21 (ou superior)
- Maven 3.8+

## Estrutura do projeto

```
biblioteca
├── pom.xml
└── src
    ├── main
    │   └── java
    │       ├── app
    │       │   └── App.java
    │       └── model
    │           ├── ItemBiblioteca.java   (classe abstrata)
    │           ├── Livro.java
    │           ├── Revista.java
    │           ├── Jornal.java           (desafio extra)
    │           ├── Emprestavel.java      (interface)
    │           └── Biblioteca.java
    └── test
        └── java
            └── model
                ├── BibliotecaTest.java
                ├── LivroTest.java
                └── RevistaJornalTest.java
```

## Como compilar

```bash
mvn compile
```

## Como rodar os testes

```bash
mvn test
```

## Como executar o sistema

Opção 1 — via plugin exec (não precisa gerar o JAR antes):

```bash
mvn exec:java
```

Opção 2 — gerando o JAR executável e rodando com `java -jar`:

```bash
mvn package
java -jar target/biblioteca.jar
```

## Funcionalidades

O sistema roda no terminal com o seguinte menu:

```
===== BIBLIOTECA =====
1 - Novo livro
2 - Nova revista
3 - Novo jornal (desafio extra)
4 - Listar itens
5 - Buscar item
6 - Remover item
7 - Emprestar livro
8 - Devolver livro
0 - Sair
```

Ao iniciar, o sistema já carrega alguns itens de exemplo (2 livros, 1
revista e 1 jornal) só para facilitar os testes manuais.

## Conceitos de POO aplicados

| Conceito              | Onde aparece                                                        |
|------------------------|---------------------------------------------------------------------|
| Classe abstrata        | `ItemBiblioteca` (método `getTipo()` abstrato)                     |
| Herança                | `Livro`, `Revista` e `Jornal` estendem `ItemBiblioteca`             |
| Interface              | `Emprestavel`, implementada apenas por `Livro`                     |
| Encapsulamento         | Atributos privados com getters/setters em todas as classes         |
| Polimorfismo           | `ArrayList<ItemBiblioteca>` armazenando tipos diferentes            |
| Sobrescrita (`@Override`)| `getTipo()` e `toString()` em cada subclasse                      |
| Uso de `super`          | Construtores de `Livro`, `Revista` e `Jornal` chamando `super(...)`|

## Correspondência com o projeto Agenda

| Agenda                | Biblioteca                  |
|------------------------|------------------------------|
| `Contato`             | `ItemBiblioteca`             |
| `ContatoPessoal`      | `Livro`                      |
| `ContatoProfissional` | `Revista`                    |
| `Favoritavel`         | `Emprestavel`                |
| `Agenda`              | `Biblioteca`                 |
| `ArrayList<Contato>`  | `ArrayList<ItemBiblioteca>`  |

## Observações

- O item **Jornal** (desafio extra sugerido na especificação) já vem
  implementado, com atributo `data`.
- `Biblioteca.buscarPorTitulo(...)` faz busca parcial e sem diferenciar
  maiúsculas/minúsculas (ex.: buscar "senhor" encontra "Senhor dos Anéis").
- `Biblioteca.remover(...)` remove por título exato (ignorando
  maiúsculas/minúsculas).
- Tentar emprestar um livro já emprestado, ou devolver um livro que não
  está emprestado, lança `IllegalStateException` com mensagem explicativa
  — tratada e exibida de forma amigável no menu do `App`.
