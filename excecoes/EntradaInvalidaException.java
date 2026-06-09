package excecoes;

/**
 * Excecao lancada quando os dados fornecidos para uma partida sao invalidos.
 * Garante a seguranca e integridade das informacoes inseridas pelo usuario no sistema.
 * * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 1.0
 * @since 2026
 */
public class EntradaInvalidaException extends Exception {

    /**
     * Construtor padrao da excecao.
     * * @param mensagem A mensagem detalhando o motivo da falha de validacao.
     */
    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }
}