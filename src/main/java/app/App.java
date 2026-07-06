// Diz que esta classe faz parte do pacote app, onde fica o programa principal do sistema
package app;

// Importa a classe Biblioteca, que guarda e gerencia os itens cadastrados
import model.Biblioteca;
// Importa a classe abstrata ItemBiblioteca, usada para representar qualquer item da biblioteca
import model.ItemBiblioteca;
// Importa a classe Jornal, um dos tipos de item que podem ser cadastrados
import model.Jornal;
// Importa a classe Livro, um dos tipos de item que podem ser cadastrados
import model.Livro;
// Importa a classe Revista, um dos tipos de item que podem ser cadastrados
import model.Revista;

// Importa o ArrayList, usado aqui para guardar a lista de itens exibida ao usuário
import java.util.ArrayList;
// Importa esta exceção, usada para tratar erros de digitação do usuário (não utilizada diretamente, mas prevista para leitura de dados)
import java.util.InputMismatchException;
// Importa o Optional, usado para representar um item que pode ou não ter sido encontrado
import java.util.Optional;
// Importa o Scanner, usado para ler o que o usuário digita no teclado
import java.util.Scanner;

/**
 * Classe responsável por executar o Sistema de Biblioteca no terminal,
 * apresentando um menu para o usuário interagir com a {@link Biblioteca}.
 *
 * <p>Esta é a classe principal (contém o método main) e funciona como a
 * "porta de entrada" do programa: ela mostra o menu, lê a opção escolhida
 * e chama os métodos certos da Biblioteca para cadastrar, listar, buscar,
 * remover, emprestar e devolver itens.</p>
 */
// Cria a classe App, que representa o programa que roda no terminal
public class App {

    // Cria um leitor de teclado compartilhado por toda a classe, usado para ler o que o usuário digita
    private static final Scanner scanner = new Scanner(System.in);
    // Cria a biblioteca (o repositório de itens) que será usada durante toda a execução do programa
    private static final Biblioteca biblioteca = new Biblioteca();

    // Método principal, primeiro código executado quando o programa roda
    public static void main(String[] args) {
        // Chama o método que já cadastra alguns itens de exemplo, para facilitar os testes
        carregarDadosIniciais();

        // Cria uma variável que controla se o programa deve continuar rodando
        boolean executando = true;
        // Repete o bloco a seguir enquanto executando for verdadeiro
        while (executando) {
            // Mostra as opções do menu na tela
            exibirMenu();
            // Lê a opção digitada pelo usuário
            int opcao = lerOpcao();

            // Verifica qual opção foi escolhida e decide o que fazer
            switch (opcao) {
                // Se a opção for 1, chama o método que cadastra um livro
                case 1 -> cadastrarLivro();
                // Se a opção for 2, chama o método que cadastra uma revista
                case 2 -> cadastrarRevista();
                // Se a opção for 3, chama o método que cadastra um jornal
                case 3 -> cadastrarJornal();
                // Se a opção for 4, chama o método que lista todos os itens cadastrados
                case 4 -> listarItens();
                // Se a opção for 5, chama o método que busca um item pelo título
                case 5 -> buscarItem();
                // Se a opção for 6, chama o método que remove um item pelo título
                case 6 -> removerItem();
                // Se a opção for 7, chama o método que empresta um livro
                case 7 -> emprestarLivro();
                // Se a opção for 8, chama o método que devolve um livro
                case 8 -> devolverLivro();
                // Se a opção for 0, o usuário quer encerrar o programa
                case 0 -> {
                    // Mostra uma mensagem de despedida
                    System.out.println("Encerrando o sistema. Até logo!");
                    // Muda a variável para false, o que fará o while parar de repetir
                    executando = false;
                }
                // Se a opção não bater com nenhum caso, avisa que é inválida
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
            // Imprime uma linha em branco, só para separar visualmente cada rodada do menu
            System.out.println();
        }
        // Fecha o leitor de teclado, liberando o recurso usado pelo programa
        scanner.close();
    }

    // Cria o método que mostra as opções do menu na tela
    private static void exibirMenu() {
        // Imprime o título do menu
        System.out.println("===== BIBLIOTECA =====");
        // Imprime a opção de cadastrar um novo livro
        System.out.println("1 - Novo livro");
        // Imprime a opção de cadastrar uma nova revista
        System.out.println("2 - Nova revista");
        // Imprime a opção de cadastrar um novo jornal
        System.out.println("3 - Novo jornal (desafio extra)");
        // Imprime a opção de listar todos os itens
        System.out.println("4 - Listar itens");
        // Imprime a opção de buscar um item pelo título
        System.out.println("5 - Buscar item");
        // Imprime a opção de remover um item pelo título
        System.out.println("6 - Remover item");
        // Imprime a opção de emprestar um livro
        System.out.println("7 - Emprestar livro");
        // Imprime a opção de devolver um livro
        System.out.println("8 - Devolver livro");
        // Imprime a opção de encerrar o programa
        System.out.println("0 - Sair");
        // Imprime a mensagem pedindo para o usuário digitar uma opção
        System.out.print("Escolha uma opção: ");
    }

    // Cria o método que lê a opção digitada pelo usuário e a transforma em número
    private static int lerOpcao() {
        // Tenta executar o código abaixo, prevendo que pode dar erro
        try {
            // Lê a linha digitada, remove espaços das pontas e converte o texto em número inteiro
            int opcao = Integer.parseInt(scanner.nextLine().trim());
            // Retorna o número convertido
            return opcao;
        } catch (NumberFormatException e) {
            // Captura o erro caso o texto digitado não seja um número válido
            // Retorna -1, um valor que não existe no menu, fazendo cair no caso "opção inválida"
            return -1;
        }
    }

    // Cria o método que cadastra um novo livro na biblioteca
    private static void cadastrarLivro() {
        // Pede ao usuário para digitar o título do livro
        System.out.print("Título: ");
        // Lê o título digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();
        // Pede ao usuário para digitar o autor do livro
        System.out.print("Autor: ");
        // Lê o autor digitado e remove espaços das pontas
        String autor = scanner.nextLine().trim();

        // Cria um novo objeto Livro com os dados digitados e adiciona na biblioteca
        biblioteca.adicionar(new Livro(titulo, autor));
        // Avisa o usuário que o cadastro deu certo
        System.out.println("Livro cadastrado com sucesso!");
    }

    // Cria o método que cadastra uma nova revista na biblioteca
    private static void cadastrarRevista() {
        // Pede ao usuário para digitar o título da revista
        System.out.print("Título: ");
        // Lê o título digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();
        // Pede ao usuário para digitar o autor da revista
        System.out.print("Autor: ");
        // Lê o autor digitado e remove espaços das pontas
        String autor = scanner.nextLine().trim();
        // Pede ao usuário para digitar a edição da revista
        System.out.print("Edição: ");
        // Lê a edição digitada e remove espaços das pontas
        String edicao = scanner.nextLine().trim();

        // Cria um novo objeto Revista com os dados digitados e adiciona na biblioteca
        biblioteca.adicionar(new Revista(titulo, autor, edicao));
        // Avisa o usuário que o cadastro deu certo
        System.out.println("Revista cadastrada com sucesso!");
    }

    // Cria o método que cadastra um novo jornal na biblioteca
    private static void cadastrarJornal() {
        // Pede ao usuário para digitar o título do jornal
        System.out.print("Título: ");
        // Lê o título digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();
        // Pede ao usuário para digitar o autor do jornal
        System.out.print("Autor: ");
        // Lê o autor digitado e remove espaços das pontas
        String autor = scanner.nextLine().trim();
        // Pede ao usuário para digitar a data de publicação do jornal
        System.out.print("Data (dd/mm/aaaa): ");
        // Lê a data digitada e remove espaços das pontas
        String data = scanner.nextLine().trim();

        // Cria um novo objeto Jornal com os dados digitados e adiciona na biblioteca
        biblioteca.adicionar(new Jornal(titulo, autor, data));
        // Avisa o usuário que o cadastro deu certo
        System.out.println("Jornal cadastrado com sucesso!");
    }

    // Cria o método que mostra todos os itens cadastrados na tela
    private static void listarItens() {
        // Pede à biblioteca a lista de todos os itens cadastrados
        ArrayList<ItemBiblioteca> itens = biblioteca.listar();
        // Verifica se a lista está vazia (sem nenhum item)
        if (itens.isEmpty()) {
            // Avisa que não há itens para mostrar
            System.out.println("Nenhum item cadastrado.");
            // Encerra o método aqui, pois não há nada mais a fazer
            return;
        }
        // Imprime um cabeçalho com a quantidade total de itens
        System.out.println("----- Itens cadastrados (" + itens.size() + ") -----");
        // Percorre cada item da lista, um de cada vez
        for (ItemBiblioteca item : itens) {
            // Imprime o item (usa o toString de cada classe para mostrar os dados)
            System.out.println(item);
        }
    }

    // Cria o método que busca um item pelo título digitado
    private static void buscarItem() {
        // Pede ao usuário para digitar o título ou parte dele
        System.out.print("Digite o título (ou parte dele) para buscar: ");
        // Lê o texto digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();

        // Pede à biblioteca que procure um item com esse título
        Optional<ItemBiblioteca> encontrado = biblioteca.buscarPorTitulo(titulo);
        // Verifica se a busca encontrou algum item
        if (encontrado.isPresent()) {
            // Avisa que um item foi encontrado
            System.out.println("Item encontrado:");
            // Imprime os dados do item encontrado
            System.out.println(encontrado.get());
        } else {
            // Avisa que a busca não encontrou nada
            System.out.println("Nenhum item encontrado com esse título.");
        }
    }

    // Cria o método que remove um item pelo título exato digitado
    private static void removerItem() {
        // Pede ao usuário para digitar o título exato do item
        System.out.print("Digite o título exato do item a remover: ");
        // Lê o texto digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();

        // Pede à biblioteca que remova o item com esse título e guarda se deu certo
        boolean removido = biblioteca.remover(titulo);
        // Verifica se a remoção deu certo, para decidir qual mensagem mostrar
        System.out.println(removido
                // Mensagem exibida caso a remoção tenha funcionado
                ? "Item removido com sucesso!"
                // Mensagem exibida caso nenhum item tenha sido removido
                : "Nenhum item encontrado com esse título.");
    }

    // Cria o método que realiza o empréstimo de um livro
    private static void emprestarLivro() {
        // Pede ao usuário para digitar o título exato do livro
        System.out.print("Digite o título exato do livro a emprestar: ");
        // Lê o texto digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();

        // Pede à biblioteca que procure um item com esse título
        Optional<ItemBiblioteca> encontrado = biblioteca.buscarPorTitulo(titulo);
        // Verifica se nenhum item foi encontrado
        if (encontrado.isEmpty()) {
            // Avisa que não encontrou nada com esse título
            System.out.println("Nenhum item encontrado com esse título.");
            // Encerra o método aqui, pois não há item para emprestar
            return;
        }
        // Verifica se o item encontrado NÃO é do tipo Livro (usando pattern matching do instanceof)
        if (!(encontrado.get() instanceof Livro livro)) {
            // Avisa que apenas livros podem ser emprestados
            System.out.println("Este item não é um livro e não pode ser emprestado.");
            // Encerra o método aqui, pois o item não pode ser emprestado
            return;
        }
        // Tenta emprestar o livro, prevendo que pode dar erro se já estiver emprestado
        try {
            // Chama o método emprestar do livro encontrado
            livro.emprestar();
            // Avisa que o empréstimo deu certo
            System.out.println("Livro emprestado com sucesso!");
        } catch (IllegalStateException e) {
            // Captura o erro lançado caso o livro já estivesse emprestado
            // Mostra a mensagem de erro explicando o motivo
            System.out.println(e.getMessage());
        }
    }

    // Cria o método que realiza a devolução de um livro
    private static void devolverLivro() {
        // Pede ao usuário para digitar o título exato do livro
        System.out.print("Digite o título exato do livro a devolver: ");
        // Lê o texto digitado e remove espaços das pontas
        String titulo = scanner.nextLine().trim();

        // Pede à biblioteca que procure um item com esse título
        Optional<ItemBiblioteca> encontrado = biblioteca.buscarPorTitulo(titulo);
        // Verifica se nenhum item foi encontrado
        if (encontrado.isEmpty()) {
            // Avisa que não encontrou nada com esse título
            System.out.println("Nenhum item encontrado com esse título.");
            // Encerra o método aqui, pois não há item para devolver
            return;
        }
        // Verifica se o item encontrado NÃO é do tipo Livro
        if (!(encontrado.get() instanceof Livro livro)) {
            // Avisa que apenas livros podem ser devolvidos neste sistema
            System.out.println("Este item não é um livro.");
            // Encerra o método aqui, pois o item não pode ser devolvido
            return;
        }
        // Tenta devolver o livro, prevendo que pode dar erro se ele não estiver emprestado
        try {
            // Chama o método devolver do livro encontrado
            livro.devolver();
            // Avisa que a devolução deu certo
            System.out.println("Livro devolvido com sucesso!");
        } catch (IllegalStateException e) {
            // Captura o erro lançado caso o livro não estivesse emprestado
            // Mostra a mensagem de erro explicando o motivo
            System.out.println(e.getMessage());
        }
    }

    /**
     * Popula a biblioteca com alguns itens de exemplo, apenas para facilitar
     * testar o sistema assim que ele é iniciado.
     */
    // Cria o método que cadastra alguns itens de exemplo ao iniciar o programa
    private static void carregarDadosIniciais() {
        // Cadastra o livro "Dom Casmurro" como exemplo
        biblioteca.adicionar(new Livro("Dom Casmurro", "Machado de Assis"));
        // Cadastra o livro "O Cortiço" como exemplo
        biblioteca.adicionar(new Livro("O Cortiço", "Aluísio Azevedo"));
        // Cadastra a revista "Superinteressante" como exemplo
        biblioteca.adicionar(new Revista("Superinteressante", "Editora Abril", "Edição 412"));
        // Cadastra o jornal "Diário de Notícias" como exemplo
        biblioteca.adicionar(new Jornal("Diário de Notícias", "Redação", "01/07/2026"));
    }
}
