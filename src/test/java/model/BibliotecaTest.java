// Diz que esta classe de teste faz parte do pacote model, junto com as classes que ela testa
package model;

// Importa a anotação que marca um método para rodar antes de cada teste
import org.junit.jupiter.api.BeforeEach;
// Importa a anotação que marca um método como um teste automatizado
import org.junit.jupiter.api.Test;

// Importa o ArrayList, usado para guardar a lista de itens durante os testes
import java.util.ArrayList;
// Importa o Optional, usado para representar um resultado que pode ou não existir
import java.util.Optional;

// Importa os métodos de verificação (assertEquals, assertTrue, etc.) usados nos testes
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes automatizados da classe {@link Biblioteca}.
 *
 * <p>Aqui verificamos, de forma automática, se os métodos de adicionar,
 * listar, buscar e remover itens da Biblioteca funcionam como esperado.</p>
 */
// Cria a classe de teste BibliotecaTest, responsável por testar a classe Biblioteca
class BibliotecaTest {

    // Atributo que guarda a biblioteca usada em cada teste
    private Biblioteca biblioteca;

    // Avisa que o método abaixo roda antes de cada teste, deixando tudo "limpo"
    @BeforeEach
    // Cria o método que prepara o ambiente antes de cada teste
    void setUp() {
        // Cria uma biblioteca nova e vazia para cada teste começar do zero
        biblioteca = new Biblioteca();
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se um item é adicionado corretamente na biblioteca
    void deveAdicionarItemComSucesso() {
        // Cria um novo livro para usar no teste
        Livro livro = new Livro("1984", "George Orwell");
        // Adiciona o livro criado na biblioteca
        biblioteca.adicionar(livro);

        // Verifica se a biblioteca agora tem exatamente 1 item
        assertEquals(1, biblioteca.total());
        // Verifica se o livro adicionado está presente na lista de itens
        assertTrue(biblioteca.listar().contains(livro));
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a biblioteca rejeita a tentativa de adicionar um item nulo
    void naoDeveAdicionarItemNulo() {
        // Verifica se tentar adicionar null lança o erro esperado
        assertThrows(IllegalArgumentException.class, () -> biblioteca.adicionar(null));
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a biblioteca consegue guardar tipos diferentes de itens juntos
    void deveListarDiferentesTiposDeItens() {
        // Adiciona um livro de exemplo
        biblioteca.adicionar(new Livro("Livro A", "Autor A"));
        // Adiciona uma revista de exemplo
        biblioteca.adicionar(new Revista("Revista B", "Autor B", "Ed. 1"));
        // Adiciona um jornal de exemplo
        biblioteca.adicionar(new Jornal("Jornal C", "Autor C", "01/01/2026"));

        // Pede à biblioteca a lista de todos os itens cadastrados
        ArrayList<ItemBiblioteca> itens = biblioteca.listar();
        // Verifica se a lista tem exatamente os 3 itens adicionados
        assertEquals(3, itens.size());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a busca funciona mesmo digitando só parte do título, em qualquer caixa
    void deveBuscarPorTituloParcialIgnorandoCase() {
        // Adiciona um livro de exemplo para buscar depois
        biblioteca.adicionar(new Livro("Senhor dos Anéis", "Tolkien"));

        // Busca pelo título usando apenas uma parte, em letras minúsculas
        Optional<ItemBiblioteca> resultado = biblioteca.buscarPorTitulo("senhor");

        // Verifica se a busca encontrou algum resultado
        assertTrue(resultado.isPresent());
        // Verifica se o autor do item encontrado é o esperado
        assertEquals("Tolkien", resultado.get().getAutor());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se a busca retorna vazio quando nada corresponde ao título buscado
    void buscaDeveRetornarVazioQuandoNaoEncontrar() {
        // Adiciona um livro de exemplo
        biblioteca.adicionar(new Livro("Senhor dos Anéis", "Tolkien"));

        // Busca por um título que não existe
        Optional<ItemBiblioteca> resultado = biblioteca.buscarPorTitulo("inexistente");

        // Verifica se o resultado da busca está vazio
        assertTrue(resultado.isEmpty());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se um item é removido corretamente pelo título
    void deveRemoverItemPorTitulo() {
        // Adiciona um livro de exemplo para remover depois
        biblioteca.adicionar(new Livro("Livro Removível", "Autor X"));

        // Tenta remover o item pelo título exato
        boolean removido = biblioteca.remover("Livro Removível");

        // Verifica se a remoção retornou verdadeiro (deu certo)
        assertTrue(removido);
        // Verifica se a biblioteca ficou sem nenhum item depois da remoção
        assertEquals(0, biblioteca.total());
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se tentar remover um título inexistente retorna falso
    void removerDeveRetornarFalseQuandoTituloNaoExiste() {
        // Tenta remover um item que nunca foi cadastrado
        boolean removido = biblioteca.remover("Não existe");
        // Verifica se o resultado da remoção foi falso
        assertFalse(removido);
    }

    // Avisa que o método abaixo é um teste automatizado
    @Test
    // Testa se alterar a lista retornada por listar() não afeta a biblioteca original
    void listarDeveRetornarCopiaDefensiva() {
        // Adiciona um livro de exemplo
        biblioteca.adicionar(new Livro("Livro Original", "Autor"));

        // Pede à biblioteca a lista de itens (deve ser uma cópia)
        ArrayList<ItemBiblioteca> copia = biblioteca.listar();
        // Esvazia a cópia da lista, tentando "bagunçar" os dados
        copia.clear();

        // Verifica se a biblioteca continua com 1 item, mesmo após limpar a cópia
        assertEquals(1, biblioteca.total(), "Alterar a lista retornada não deve afetar a biblioteca");
    }
}
