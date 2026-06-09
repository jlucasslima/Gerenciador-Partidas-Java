package gui;

import controle.GerenciadorCopa;
import modelo.Partida;
import excecoes.EntradaInvalidaException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interface Grafica Profissional (GUI) para a Tabela da Copa do Mundo.
 *
 * @author João Lucas, Pedro Chagas, Eduardo Avancini, Isabela Nicola
 * @version 4.1
 * @since 2026
 */
public class TelaCopa extends JFrame {
    
    private GerenciadorCopa gerenciador;
    
    // Inputs
    private JTextField txtData;
    private JTextField txtSelecaoCasa;
    private JTextField txtGolsCasa;
    private JTextField txtSelecaoVisitante;
    private JTextField txtGolsVisitante;
    private JTextField txtEstadio;
    
    // Tabela Visual
    private JTable tabelaVisaoGeral;
    private DefaultTableModel modeloTabela;
    
    // Navegador
    private JLabel lblPartidaNavegador;
    private JButton btnAnterior;
    private JButton btnProximo;

    /**
     * Construtor da TelaCopa.
     */
    public TelaCopa() {
        gerenciador = new GerenciadorCopa();
        configurarJanela();
        inicializarComponentes();
        atualizarInterface();
    }

    /**
     * Configura as propriedades básicas da janela principal.
     */
    private void configurarJanela() {
        setTitle("Gerenciador da Copa do Mundo - Estruturas Dinamicas");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));
    }

    /**
     * Inicializa todos os componentes visuais da aplicação.
     */
    private void inicializarComponentes() {
        // --- PAINEL DE CADASTRO (TOPO) ---
        JPanel painelTopo = new JPanel(new BorderLayout());
        JPanel painelInputs = new JPanel(new GridLayout(3, 4, 10, 10));
        painelInputs.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Cadastrar Novo Jogo"));
        painelInputs.setBackground(new Color(245, 245, 250));

        txtData = new JTextField();
        txtSelecaoCasa = new JTextField();
        txtGolsCasa = new JTextField();
        txtSelecaoVisitante = new JTextField();
        txtGolsVisitante = new JTextField();
        txtEstadio = new JTextField();

        painelInputs.add(new JLabel(" Data do Jogo:")); painelInputs.add(txtData);
        painelInputs.add(new JLabel(" Estadio/Local:")); painelInputs.add(txtEstadio);
        painelInputs.add(new JLabel(" Mandante:")); painelInputs.add(txtSelecaoCasa);
        painelInputs.add(new JLabel(" Gols Mand.:")); painelInputs.add(txtGolsCasa);
        painelInputs.add(new JLabel(" Visitante:")); painelInputs.add(txtSelecaoVisitante);
        painelInputs.add(new JLabel(" Gols Vis.:")); painelInputs.add(txtGolsVisitante);

        JPanel painelBotoesAcao = new JPanel(new FlowLayout());
        painelBotoesAcao.setBackground(new Color(245, 245, 250));
        
        JButton btnAdicionar = new JButton("✔ Cadastrar Partida");
        btnAdicionar.setBackground(new Color(46, 204, 113)); btnAdicionar.setForeground(Color.WHITE);
        btnAdicionar.addActionListener(new BotaoAdicionarListener());
        
        JButton btnRemover = new JButton("✖ Desfazer Último");
        btnRemover.setBackground(new Color(231, 76, 60)); btnRemover.setForeground(Color.WHITE);
        btnRemover.addActionListener(new BotaoRemoverListener());

        painelBotoesAcao.add(btnAdicionar);
        painelBotoesAcao.add(btnRemover);

        painelTopo.add(painelInputs, BorderLayout.CENTER);
        painelTopo.add(painelBotoesAcao, BorderLayout.SOUTH);

        // --- PAINEL DA TABELA (CENTRO) ---
        String[] colunas = {"Data", "Mandante", "Placar", "Visitante", "Estádio"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaVisaoGeral = new JTable(modeloTabela);
        tabelaVisaoGeral.setRowHeight(30);
        tabelaVisaoGeral.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabelaVisaoGeral.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        tabelaVisaoGeral.getTableHeader().setBackground(new Color(41, 128, 185));
        tabelaVisaoGeral.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollTabela = new JScrollPane(tabelaVisaoGeral);
        scrollTabela.setBorder(BorderFactory.createTitledBorder("Visão Geral da Lista"));

        // --- NAVEGADOR DA LISTA DUPLAMENTE LIGADA (BASE) ---
        JPanel painelNavegacao = new JPanel(new BorderLayout());
        
        // ALTERAÇÃO SOLICITADA AQUI: Título alterado para "Navegador de Partidas"
        painelNavegacao.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE), "Navegador de Partidas"));
        painelNavegacao.setBackground(new Color(230, 240, 255));

        lblPartidaNavegador = new JLabel("Nenhum nó na lista.", SwingConstants.CENTER);
        lblPartidaNavegador.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblPartidaNavegador.setForeground(new Color(44, 62, 80));
        lblPartidaNavegador.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JPanel painelBotoesNav = new JPanel(new FlowLayout());
        painelBotoesNav.setBackground(new Color(230, 240, 255));
        
        btnAnterior = new JButton("◄ Partida Anterior");
        btnAnterior.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnAnterior.addActionListener(e -> { gerenciador.voltarCursor(); atualizarNavegador(); });

        btnProximo = new JButton("Próxima Partida ►");
        btnProximo.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnProximo.addActionListener(e -> { gerenciador.avancarCursor(); atualizarNavegador(); });

        painelBotoesNav.add(btnAnterior);
        painelBotoesNav.add(btnProximo);

        painelNavegacao.add(lblPartidaNavegador, BorderLayout.CENTER);
        painelNavegacao.add(painelBotoesNav, BorderLayout.SOUTH);

        // Montando a tela com as proporções corretas
        add(painelTopo, BorderLayout.NORTH);
        add(scrollTabela, BorderLayout.CENTER);
        add(painelNavegacao, BorderLayout.SOUTH);
        setVisible(true);
    }

    /**
     * Atualiza os dados exibidos na tabela e sincroniza o navegador de posições.
     */
    private void atualizarInterface() {
        modeloTabela.setRowCount(0); 
        Object[][] dados = gerenciador.obterDadosTabela();
        for (Object[] linha : dados) { modeloTabela.addRow(linha); }
        atualizarNavegador();
    }

    /**
     * Sincroniza o estado dos botões e o texto do visor inferior com o ponteiro atual da lista.
     */
    private void atualizarNavegador() {
        Partida atual = gerenciador.getPartidaCursor();
        if (atual == null) {
            lblPartidaNavegador.setText("Lista Vazia");
            btnAnterior.setEnabled(false);
            btnProximo.setEnabled(false);
        } else {
            lblPartidaNavegador.setText(atual.getData() + " | " + atual.getSelecaoCasa() + " " + atual.getGolsCasa() + " x " + atual.getGolsVisitante() + " " + atual.getSelecaoVisitante());
            btnAnterior.setEnabled(gerenciador.temAnterior());
            btnProximo.setEnabled(gerenciador.temProximo());
        }
    }

    /**
     * Limpa os campos de preenchimento após inserções limpas.
     */
    private void limparCampos() {
        txtData.setText(""); txtSelecaoCasa.setText(""); txtGolsCasa.setText("");
        txtSelecaoVisitante.setText(""); txtGolsVisitante.setText(""); txtEstadio.setText("");
        txtData.requestFocus(); 
    }

    /**
     * Ouvinte interno para monitorar o clique de cadastro de novas partidas.
     */
    private class BotaoAdicionarListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String data = txtData.getText();
                String casa = txtSelecaoCasa.getText();
                String visitante = txtSelecaoVisitante.getText();
                String estadio = txtEstadio.getText();
                int golsCasa = Integer.parseInt(txtGolsCasa.getText());
                int golsVisitante = Integer.parseInt(txtGolsVisitante.getText());

                Partida novaPartida = new Partida(data, casa, visitante, estadio);
                novaPartida.setPlacar(golsCasa, golsVisitante);

                gerenciador.adicionarJogo(novaPartida);
                atualizarInterface();
                limparCampos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(TelaCopa.this, "Gols devem ser números inteiros.", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (EntradaInvalidaException ex) {
                JOptionPane.showMessageDialog(TelaCopa.this, ex.getMessage(), "Erro de Validação", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /**
     * Ouvinte interno para monitorar ações de exclusão da lista.
     */
    private class BotaoRemoverListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                gerenciador.removerUltimoJogo();
                atualizarInterface();
            } catch (EntradaInvalidaException ex) {
                JOptionPane.showMessageDialog(TelaCopa.this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}