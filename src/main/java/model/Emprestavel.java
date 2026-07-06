// Diz que esta interface faz parte do "pacote" model, ou seja, do grupo de classes que representam os dados do sistema
package model;

/**
 * Interface que representa um "contrato" para itens que podem ser emprestados.
 *
 * <p>Uma interface, na Programação Orientada a Objetos, funciona como uma promessa:
 * toda classe que "assinar" esse contrato (usando a palavra-chave implements)
 * é obrigada a criar o próprio código para os métodos emprestar() e devolver().</p>
 *
 * <p>Neste sistema, apenas a classe {@link Livro} implementa esta interface,
 * pois é o único tipo de item que pode ser emprestado e devolvido.</p>
 */
// Cria a interface chamada Emprestavel, que é um contrato de comportamento
public interface Emprestavel {

    // Declara que toda classe que implementar essa interface deve ter um método emprestar()
    void emprestar();

    // Declara que toda classe que implementar essa interface deve ter um método devolver()
    void devolver();
}
