// Diz que esta classe faz parte do pacote model, onde ficam as classes de dados do sistema
package model;

// Importa o ArrayList, uma "lista" que guarda vários objetos e pode crescer conforme necessário
import java.util.ArrayList;
// Importa o Optional, um tipo que representa um valor que pode existir ou não existir
import java.util.Optional;

/**
 * Classe responsável por armazenar e manipular os itens da biblioteca.
 *
 * <p>Esta classe funciona como um repositório: é ela quem guarda a lista
 * de itens (livros, revistas, jornais) e oferece métodos para adicionar,
 * listar, buscar e remover esses itens.</p>
 *
 * <p>Usa um {@code ArrayList<ItemBiblioteca>} para guardar, em uma única
 * lista, diferentes tipos de itens, explorando o polimorfismo: mesmo que
 * cada item seja de uma classe diferente (Livro, Revista, Jornal), todos
 * são tratados como ItemBiblioteca dentro da lista.</p>
 */
// Cria a classe Biblioteca, responsável por guardar e gerenciar os itens cadastrados
public class Biblioteca {

    // Atributo que guarda a lista de itens da biblioteca (não pode ser trocada por outra lista, por isso é final)
    private final ArrayList<ItemBiblioteca> itens;

    // Cria o construtor da Biblioteca, chamado quando criamos "new Biblioteca()"
    public Biblioteca() {
        // Inicializa a lista de itens vazia, pronta para receber cadastros
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona um novo item à biblioteca.
     */
    // Cria o método que adiciona um novo item na lista
    public void adicionar(ItemBiblioteca item) {
        // Verifica se o item recebido é nulo (ou seja, não existe)
        if (item == null) {
            // Lança um erro avisando que não se pode cadastrar um item nulo
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        // Adiciona o item na lista de itens da biblioteca
        itens.add(item);
    }

    /**
     * Retorna todos os itens cadastrados (cópia defensiva da lista interna).
     */
    // Cria o método que devolve todos os itens cadastrados
    public ArrayList<ItemBiblioteca> listar() {
        // Retorna uma cópia da lista, para que ninguém altere a lista original por engano
        return new ArrayList<>(itens);
    }

    /**
     * Busca o primeiro item cujo título contenha (ignorando maiúsculas/minúsculas)
     * o texto informado.
     */
    // Cria o método que procura um item pelo título
    public Optional<ItemBiblioteca> buscarPorTitulo(String titulo) {
        // Verifica se o título recebido é nulo
        if (titulo == null) {
            // Retorna um Optional vazio, indicando que não há resultado
            return Optional.empty();
        }
        // Remove espaços das pontas e deixa o texto em minúsculo, para facilitar a comparação
        String alvo = titulo.trim().toLowerCase();
        // Transforma a lista de itens em um fluxo (stream) para poder filtrar
        return itens.stream()
                // Mantém apenas os itens cujo título contenha o texto buscado
                .filter(item -> item.getTitulo().toLowerCase().contains(alvo))
                // Pega o primeiro item encontrado, dentro de um Optional
                .findFirst();
    }

    /**
     * Remove o primeiro item cujo título seja exatamente igual (ignorando
     * maiúsculas/minúsculas) ao informado.
     *
     * @return true se algum item foi removido, false caso contrário.
     */
    // Cria o método que remove um item da lista pelo título exato
    public boolean remover(String titulo) {
        // Verifica se o título recebido é nulo
        if (titulo == null) {
            // Retorna false, pois não é possível remover algo sem título
            return false;
        }
        // Remove espaços das pontas e deixa o texto em minúsculo, para facilitar a comparação
        String alvo = titulo.trim().toLowerCase();
        // Remove o item cujo título seja igual ao buscado e informa se algo foi removido
        return itens.removeIf(item -> item.getTitulo().equalsIgnoreCase(alvo));
    }

    /**
     * Quantidade de itens atualmente cadastrados.
     */
    // Cria o método que informa quantos itens existem cadastrados
    public int total() {
        // Retorna o tamanho da lista de itens
        return itens.size();
    }
}
