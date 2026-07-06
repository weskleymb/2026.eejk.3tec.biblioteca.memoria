// Diz que esta classe faz parte do pacote model, onde ficam as classes de dados do sistema
package model;

/**
 * Classe que representa um livro cadastrado na biblioteca.
 *
 * <p>Livro herda (extends) de {@link ItemBiblioteca}, ou seja, ganha de graça
 * os atributos título e autor, sem precisar reescrevê-los. Além disso, Livro
 * implementa (implements) a interface {@link Emprestavel}, pois é o único
 * tipo de item deste sistema que pode ser emprestado e devolvido.</p>
 */
// Cria a classe Livro, que herda de ItemBiblioteca e segue o contrato Emprestavel
public class Livro extends ItemBiblioteca implements Emprestavel {

    // Atributo que guarda se o livro está emprestado (true) ou disponível (false)
    private boolean emprestado;

    // Cria o construtor do Livro, recebendo título e autor
    public Livro(String titulo, String autor) {
        // Chama o construtor da classe mãe (ItemBiblioteca) para guardar título e autor
        super(titulo, autor);
        // Define que todo livro novo começa como não emprestado (disponível)
        this.emprestado = false;
    }

    // Avisa que este método está implementando o método da interface Emprestavel
    @Override
    // Cria o método que representa a ação de emprestar o livro
    public void emprestar() {
        // Verifica se o livro já está emprestado
        if (emprestado) {
            // Lança um erro avisando que não é possível emprestar de novo
            throw new IllegalStateException(
                    // Monta a mensagem de erro com o título do livro
                    "O livro \"" + getTitulo() + "\" já está emprestado.");
        }
        // Marca o livro como emprestado
        this.emprestado = true;
    }

    // Avisa que este método está implementando o método da interface Emprestavel
    @Override
    // Cria o método que representa a ação de devolver o livro
    public void devolver() {
        // Verifica se o livro NÃO está emprestado
        if (!emprestado) {
            // Lança um erro avisando que não é possível devolver algo que não foi emprestado
            throw new IllegalStateException(
                    // Monta a mensagem de erro com o título do livro
                    "O livro \"" + getTitulo() + "\" não está emprestado.");
        }
        // Marca o livro como disponível novamente
        this.emprestado = false;
    }

    // Cria o método getter que informa se o livro está emprestado
    public boolean isEmprestado() {
        // Retorna o valor atual do atributo emprestado
        return emprestado;
    }

    // Avisa que este método está sobrescrevendo o método abstrato da classe mãe
    @Override
    // Cria o método que informa qual é o tipo deste item
    public String getTipo() {
        // Retorna o texto "Livro" como o tipo deste item
        return "Livro";
    }

    // Avisa que este método está sobrescrevendo o método toString da classe mãe
    @Override
    // Cria o método que define como o livro aparece quando é impresso
    public String toString() {
        // Escolhe o texto do status de acordo com o valor de emprestado
        String status = emprestado ? "Emprestado" : "Disponível";
        // Junta as informações da classe mãe com o status do livro
        return super.toString() + " | Status: " + status;
    }
}
