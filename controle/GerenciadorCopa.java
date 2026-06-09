package controle;

import eds.listaDuplamenteLigada.ListaDuplamenteLigada;
import modelo.Partida;
import excecoes.EntradaInvalidaException;

/**
 * Faz a ponte entre a GUI e a Lista Duplamente Ligada, gerenciando a navegacao.
 *
 * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 4.0
 * @since 2026
 */
public class GerenciadorCopa {
    
    private ListaDuplamenteLigada<Partida> listaJogos;
    @SuppressWarnings("rawtypes")
    private ListaDuplamenteLigada.No cursorNavegacao;

    public GerenciadorCopa() {
        this.listaJogos = new ListaDuplamenteLigada<>();
        this.cursorNavegacao = null;
    }

    public void adicionarJogo(Partida partida) {
        listaJogos.inserirFim(partida);
        reiniciarNavegacao();
    }

    public void removerUltimoJogo() throws EntradaInvalidaException {
        if (listaJogos.estaVazia()) {
            throw new EntradaInvalidaException("A tabela ja esta vazia.");
        }
        listaJogos.removerFim();
        reiniciarNavegacao();
    }

    @SuppressWarnings("rawtypes")
    public Object[][] obterDadosTabela() {
        int qtd = listaJogos.getQtdNos();
        Object[][] dados = new Object[qtd][5]; // Agora sao 5 colunas (Data inclusa)
        
        ListaDuplamenteLigada.No atual = listaJogos.getInicio();
        int linha = 0;
        
        while (atual != null) {
            Partida p = (Partida) atual.getConteudo();
            dados[linha][0] = p.getData();
            dados[linha][1] = p.getSelecaoCasa();
            dados[linha][2] = p.getGolsCasa() + " x " + p.getGolsVisitante();
            dados[linha][3] = p.getSelecaoVisitante();
            dados[linha][4] = p.getEstadio();
            
            atual = atual.getProximo();
            linha++;
        }
        return dados;
    }

    // --- NAVEGADOR DA LISTA DUPLAMENTE LIGADA ---
    public void reiniciarNavegacao() {
        cursorNavegacao = listaJogos.getInicio();
    }

    public Partida getPartidaCursor() {
        if (cursorNavegacao == null) return null;
        return (Partida) cursorNavegacao.getConteudo();
    }

    public boolean temProximo() {
        return cursorNavegacao != null && cursorNavegacao.getProximo() != null;
    }

    public boolean temAnterior() {
        return cursorNavegacao != null && cursorNavegacao.getAnterior() != null;
    }

    public void avancarCursor() {
        if (temProximo()) cursorNavegacao = cursorNavegacao.getProximo();
    }

    public void voltarCursor() {
        if (temAnterior()) cursorNavegacao = cursorNavegacao.getAnterior();
    }
}