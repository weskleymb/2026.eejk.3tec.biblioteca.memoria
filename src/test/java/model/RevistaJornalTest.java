// Diz que esta classe de teste faz parte do pacote model, junto com as classes que ela testa
package model;

// Importa a anotação que marca um método como um teste automatizado
import org.junit.jupiter.api.Test;

// Importa os métodos de verificação (assertEquals, assertTrue, etc.) usados nos testes
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes automatizados das classes {@link Revista} e {@link Jornal}.
 *
 * <p>Aqui verificamos se os atributos próprios de cada classe (edição e
 * data) são guardados corretamente e se, como esperado, nenhuma das duas
 * classes implementa a interface {@link Emprestavel}.</p>
 */
// Cria a classe de teste RevistaJornalTest, responsável por testar Revista e Jornal
class RevistaJornalTest {

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a revista guarda corretamente o valor da edição
    void revistaDeveArmazenarEdicao() {
        // Cria uma nova revista para o teste
        Revista revista = new Revista("Título", "Autor", "Edição 100");
        // Verifica se a edição guardada é a mesma que foi informada
        assertEquals("Edição 100", revista.getEdicao());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a revista realmente não pode ser tratada como Emprestavel
    void revistaNaoDeveImplementarEmprestavel() {
        // Cria uma nova revista para o teste
        Revista revista = new Revista("Título", "Autor", "Edição 1");
        // Verifica se a revista não é uma instância de Emprestavel
        assertFalse(revista instanceof Emprestavel,
                // Mensagem mostrada caso o teste falhe
                "Revista não deve poder ser emprestada neste sistema.");
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o método getTipo() da revista retorna o texto correto
    void getTipoDaRevistaDeveRetornarRevista() {
        // Cria uma nova revista para o teste
        Revista revista = new Revista("Título", "Autor", "Edição 1");
        // Verifica se o tipo retornado é exatamente "Revista"
        assertEquals("Revista", revista.getTipo());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o jornal guarda corretamente o valor da data
    void jornalDeveArmazenarData() {
        // Cria um novo jornal para o teste
        Jornal jornal = new Jornal("Título", "Autor", "05/07/2026");
        // Verifica se a data guardada é a mesma que foi informada
        assertEquals("05/07/2026", jornal.getData());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se o método getTipo() do jornal retorna o texto correto
    void getTipoDoJornalDeveRetornarJornal() {
        // Cria um novo jornal para o teste
        Jornal jornal = new Jornal("Título", "Autor", "05/07/2026");
        // Verifica se o tipo retornado é exatamente "Jornal"
        assertEquals("Jornal", jornal.getTipo());
    }
}
