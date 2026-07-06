// Diz que esta classe faz parte do pacote model, onde ficam as classes de dados do sistema
package model;

/**
 * Classe abstrata que representa um item genérico da biblioteca.
 *
 * <p>Uma classe abstrata é uma classe que não pode ser instanciada diretamente
 * (ou seja, nunca fazemos "new ItemBiblioteca()"). Ela serve apenas como uma
 * "base" para outras classes mais específicas, como {@link Livro},
 * {@link Revista} e {@link Jornal}, que herdam dela usando extends.</p>
 *
 * <p>Essa classe guarda os atributos (dados) que todo item da biblioteca tem
 * em comum: título e autor. Ela também declara um método abstrato,
 * getTipo(), que obriga cada subclasse a dizer qual é o seu próprio tipo.</p>
 */
// Cria a classe abstrata ItemBiblioteca, que serve de base para outras classes
public abstract class ItemBiblioteca {

    // Atributo privado que guarda o título do item (encapsulamento: só a própria classe mexe direto nele)
    private String titulo;
    // Atributo privado que guarda o nome do autor do item
    private String autor;

    // Cria o construtor, usado para montar um novo objeto com título e autor
    public ItemBiblioteca(String titulo, String autor) {
        // Guarda o título recebido no atributo da classe
        this.titulo = titulo;
        // Guarda o autor recebido no atributo da classe
        this.autor = autor;
    }

    // Cria o método getter, que permite ler o título de fora da classe
    public String getTitulo() {
        // Retorna o título guardado no objeto
        return titulo;
    }

    // Cria o método setter, que permite alterar o título de fora da classe
    public void setTitulo(String titulo) {
        // Atualiza o atributo título com o novo valor recebido
        this.titulo = titulo;
    }

    // Cria o método getter, que permite ler o autor de fora da classe
    public String getAutor() {
        // Retorna o autor guardado no objeto
        return autor;
    }

    // Cria o método setter, que permite alterar o autor de fora da classe
    public void setAutor(String autor) {
        // Atualiza o atributo autor com o novo valor recebido
        this.autor = autor;
    }

    /**
     * Cada subclasse deve informar o próprio tipo (ex.: "Livro", "Revista").
     */
    // Declara um método sem corpo (abstrato), que cada subclasse é obrigada a implementar do seu jeito
    public abstract String getTipo();

    // Avisa ao compilador que este método está sobrescrevendo um método da classe Object
    @Override
    // Cria o método que define como o objeto aparece quando é impresso com System.out.println
    public String toString() {
        // Monta e retorna um texto formatado com tipo, título e autor
        return String.format("[%s] Título: %s | Autor: %s", getTipo(), titulo, autor);
    }
}
