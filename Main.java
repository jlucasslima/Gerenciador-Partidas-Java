import gui.TelaCopa;
import javax.swing.SwingUtilities;

/**
 * Classe de entrada principal do projeto da Copa do Mundo.
 * Localizada na raiz do projeto para facilitar a execucao direta no BlueJ.
 *
 * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 1.0
 * @since 2026
 */
public class Main {

    /**
     * Metodo principal que inicia a aplicacao grafica.
     * * @param args Argumentos da linha de comando.
     */
    public static void main(String[] args) {
        // Garante que a interface grafica rode na Thread correta do Swing
        SwingUtilities.invokeLater(() -> {
            new TelaCopa();
        });
    }
}