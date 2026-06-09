package estruturas;

import modelo.Partida;

/**
 * Representa um elo (No) da Lista Duplamente Ligada.
 * Armazena a informacao da Partida e as referencias bi-direcionais para
 * navegacao na estrutura de dados.
 *
 * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 1.0
 * @since 2026
 */
public class No {
    
    private Partida info;
    private No anterior;
    private No proximo;

    /**
     * Construtor do No.
     * Inicializa o elemento com a partida correspondente e aterra os ponteiros.
     * * @param info Objeto Partida a ser armazenado neste No.
     */
    public No(Partida info) {
        this.info = info;
        this.anterior = null;
        this.proximo = null;
    }

    /**
     * Retorna a informacao (Partida) armazenada neste No.
     * * @return O objeto Partida deste No.
     */
    public Partida getInfo() {
        return info;
    }

    /**
     * Define a informacao (Partida) a ser armazenada neste No.
     * * @param info O novo objeto Partida.
     */
    public void setInfo(Partida info) {
        this.info = info;
    }

    /**
     * Retorna a referencia para o No anterior na lista.
     * * @return O No anterior.
     */
    public No getAnterior() {
        return anterior;
    }

    /**
     * Define a referencia para o No anterior na lista.
     * * @param anterior O novo No anterior.
     */
    public void setAnterior(No anterior) {
        this.anterior = anterior;
    }

    /**
     * Retorna a referencia para o proximo No na lista.
     * * @return O proximo No.
     */
    public No getProximo() {
        return proximo;
    }

    /**
     * Define a referencia para o proximo No na lista.
     * * @param proximo O novo proximo No.
     */
    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}