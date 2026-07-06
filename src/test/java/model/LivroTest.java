// Diz que esta classe de teste faz parte do pacote model, junto com as classes que ela testa
package model;

// Importa a anotação que marca um método como um teste automatizado
import org.junit.jupiter.api.Test;

// Importa os métodos de verificação (assertEquals, assertTrue, etc.) usados nos testes
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes automatizados da classe {@link Livro}.
 *
 * <p>Aqui verificamos, de forma automática, se o comportamento de
 * empréstimo e devolução do livro funciona corretamente, além de
 * conferir se o Livro realmente é um ItemBiblioteca e um Emprestavel.</p>
 */
// Cria a classe de teste LivroTest, responsável por testar a classe Livro
class LivroTest {

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se um livro recém-criado começa disponível (não emprestado)
    void livroDeveComecarComoDisponivel() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");
        // Verifica se o livro começa como não emprestado
        assertFalse(livro.isEmprestado());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se é possível emprestar um livro que está disponível
    void deveEmprestarLivroDisponivel() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");

        // Empresta o livro criado
        livro.emprestar();

        // Verifica se o livro agora está marcado como emprestado
        assertTrue(livro.isEmprestado());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o sistema impede emprestar um livro que já está emprestado
    void naoDeveEmprestarLivroJaEmprestado() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");
        // Empresta o livro pela primeira vez
        livro.emprestar();

        // Verifica se tentar emprestar de novo lança o erro esperado
        assertThrows(IllegalStateException.class, livro::emprestar);
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se é possível devolver um livro que está emprestado
    void deveDevolverLivroEmprestado() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");
        // Empresta o livro antes de tentar devolvê-lo
        livro.emprestar();

        // Devolve o livro emprestado
        livro.devolver();

        // Verifica se o livro voltou a ficar disponível
        assertFalse(livro.isEmprestado());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o sistema impede devolver um livro que não foi emprestado
    void naoDeveDevolverLivroQueNaoEstaEmprestado() {
        // Cria um novo livro, que começa disponível
        Livro livro = new Livro("Título", "Autor");

        // Verifica se tentar devolver sem ter emprestado lança o erro esperado
        assertThrows(IllegalStateException.class, livro::devolver);
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o método getTipo() do livro retorna o texto correto
    void getTipoDeveRetornarLivro() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");
        // Verifica se o tipo retornado é exatamente "Livro"
        assertEquals("Livro", livro.getTipo());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o livro realmente herda de ItemBiblioteca e implementa Emprestavel
    void livroDeveSerInstanciaDeItemBibliotecaEEmprestavel() {
        // Cria um novo livro para o teste
        Livro livro = new Livro("Título", "Autor");
        // Verifica se o livro é considerado um ItemBiblioteca (por herança)
        assertInstanceOf(ItemBiblioteca.class, livro);
        // Verifica se o livro é considerado um Emprestavel (por implementação de interface)
        assertInstanceOf(Emprestavel.class, livro);
    }
}
