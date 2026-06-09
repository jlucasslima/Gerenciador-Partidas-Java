package modelo;

import excecoes.EntradaInvalidaException;

/**
 * Representa uma partida da Copa do Mundo.
 *
 * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 4.0
 * @since 2026
 */
public class Partida {
    
    private String data;
    private String selecaoCasa;
    private String selecaoVisitante;
    private int golsCasa;
    private int golsVisitante;
    private String estadio;
    
    public Partida(String data, String selecaoCasa, String selecaoVisitante, String estadio) throws EntradaInvalidaException {
        if (data == null || data.trim().isEmpty() || 
            selecaoCasa == null || selecaoCasa.trim().isEmpty() || 
            selecaoVisitante == null || selecaoVisitante.trim().isEmpty()) {
            throw new EntradaInvalidaException("A data e os nomes das selecoes nao podem ser vazios.");
        }
        
        this.data = data;
        this.selecaoCasa = selecaoCasa;
        this.selecaoVisitante = selecaoVisitante;
        this.estadio = estadio;
        this.golsCasa = 0;
        this.golsVisitante = 0;
    }

    public void setPlacar(int golsCasa, int golsVisitante) throws EntradaInvalidaException {
        if (golsCasa < 0 || golsVisitante < 0) {
            throw new EntradaInvalidaException("O numero de gols nao pode ser negativo.");
        }
        this.golsCasa = golsCasa;
        this.golsVisitante = golsVisitante;
    }

    public String getData() { return data; }
    public String getSelecaoCasa() { return selecaoCasa; }
    public String getSelecaoVisitante() { return selecaoVisitante; }
    public int getGolsCasa() { return golsCasa; }
    public int getGolsVisitante() { return golsVisitante; }
    public String getEstadio() { return estadio; }
}