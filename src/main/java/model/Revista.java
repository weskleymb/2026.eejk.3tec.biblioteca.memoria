// Diz que esta classe faz parte do pacote model, onde ficam as classes de dados do sistema
package model;

/**
 * Classe que representa uma revista cadastrada na biblioteca.
 *
 * <p>Revista herda (extends) de {@link ItemBiblioteca}, aproveitando os
 * atributos título e autor já existentes. Diferente de {@link Livro},
 * a Revista não implementa a interface {@link Emprestavel}, pois neste
 * sistema ela apenas fica cadastrada e não pode ser emprestada.</p>
 */
// Cria a classe Revista, que herda de ItemBiblioteca
public class Revista extends ItemBiblioteca {

    // Atributo próprio da revista, que guarda o número ou nome da edição
    private String edicao;

    // Cria o construtor da Revista, recebendo título, autor e edição
    public Revista(String titulo, String autor, String edicao) {
        // Chama o construtor da classe mãe (ItemBiblioteca) para guardar título e autor
        super(titulo, autor);
        // Guarda a edição recebida no atributo da classe
        this.edicao = edicao;
    }

    // Cria o método getter, que permite ler a edição de fora da classe
    public String getEdicao() {
        // Retorna a edição guardada no objeto
        return edicao;
    }

    // Cria o método setter, que permite alterar a edição de fora da classe
    public void setEdicao(String edicao) {
        // Atualiza o atributo edicao com o novo valor recebido
        this.edicao = edicao;
    }

    // Avisa que este método está sobrescrevendo o método abstrato da classe mãe
    @Override
    // Cria o método que informa qual é o tipo deste item
    public String getTipo() {
        // Retorna o texto "Revista" como o tipo deste item
        return "Revista";
    }

    // Avisa que este método está sobrescrevendo o método toString da classe mãe
    @Override
    // Cria o método que define como a revista aparece quando é impressa
    public String toString() {
        // Junta as informações da classe mãe com a edição da revista
        return super.toString() + " | Edição: " + edicao;
    }
}
