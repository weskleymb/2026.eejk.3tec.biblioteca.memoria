// Diz que esta classe faz parte do pacote model, onde ficam as classes de dados do sistema
package model;

/**
 * Classe que representa um jornal cadastrado na biblioteca.
 *
 * <p>Este é o "desafio extra" do projeto: um novo tipo de item que herda
 * (extends) de {@link ItemBiblioteca}, reaproveitando título e autor, e
 * adiciona um atributo próprio, a data de publicação. Assim como a
 * {@link Revista}, o Jornal não implementa {@link Emprestavel}.</p>
 */
// Cria a classe Jornal, que herda de ItemBiblioteca
public class Jornal extends ItemBiblioteca {

    // Atributo próprio do jornal, que guarda a data de publicação
    private String data;

    // Cria o construtor do Jornal, recebendo título, autor e data
    public Jornal(String titulo, String autor, String data) {
        // Chama o construtor da classe mãe (ItemBiblioteca) para guardar título e autor
        super(titulo, autor);
        // Guarda a data recebida no atributo da classe
        this.data = data;
    }

    // Cria o método getter, que permite ler a data de fora da classe
    public String getData() {
        // Retorna a data guardada no objeto
        return data;
    }

    // Cria o método setter, que permite alterar a data de fora da classe
    public void setData(String data) {
        // Atualiza o atributo data com o novo valor recebido
        this.data = data;
    }

    // Avisa que este método está sobrescrevendo o método abstrato da classe mãe
    @Override
    // Cria o método que informa qual é o tipo deste item
    public String getTipo() {
        // Retorna o texto "Jornal" como o tipo deste item
        return "Jornal";
    }

    // Avisa que este método está sobrescrevendo o método toString da classe mãe
    @Override
    // Cria o método que define como o jornal aparece quando é impresso
    public String toString() {
        // Junta as informações da classe mãe com a data do jornal
        return super.toString() + " | Data: " + data;
    }
}
