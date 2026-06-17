import javax.swing.*;
import java.awt.*;

public class Cronometro extends JFrame {

    private JLabel tempoLabel;

    private JButton iniciarBtn;
    private JButton pausarBtn;
    private JButton resetarBtn;
    private JButton voltaBtn;
    private JButton salvarBtn;
    private JTextArea historico;

    private long centesimos = 0;

    private Timer timer;

    public Cronometro() {

        setTitle("Cronômetro");
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Ferramentas");

        JMenuItem abrirTimer =
                new JMenuItem("Timer Regressivo");

        abrirTimer.addActionListener(
                e -> new TimerRegressivo()
        );

        menu.add(abrirTimer);

        menuBar.add(menu);

        setJMenuBar(menuBar);
        setSize(650, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tempoLabel = new JLabel("00:00:00.00", SwingConstants.CENTER);
        tempoLabel.setFont(new Font("Consolas", Font.BOLD, 48));
        tempoLabel.setForeground(Color.WHITE);

        iniciarBtn = new JButton("Iniciar");
        pausarBtn = new JButton("Pausar");
        resetarBtn = new JButton("Resetar");
        voltaBtn = new JButton("Volta");
        salvarBtn = new JButton("Salvar");
        estilizarBotao(iniciarBtn);
        estilizarBotao(pausarBtn);
        estilizarBotao(resetarBtn);
        estilizarBotao(voltaBtn);
        estilizarBotao(salvarBtn);
        historico = new JTextArea();
        historico.setEditable(false);

        historico.setBackground(new Color(45,45,45));
        historico.setForeground(Color.WHITE);

        historico.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        14
                )
        );

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(30, 30, 30));

        add(tempoLabel, BorderLayout.CENTER);

        JPanel painel = new JPanel();
        painel.setBackground(new Color(30, 30, 30));

        painel.add(iniciarBtn);
        painel.add(pausarBtn);
        painel.add(resetarBtn);
        painel.add(voltaBtn);
        painel.add(salvarBtn);

        add(painel, BorderLayout.SOUTH);
        JScrollPane scroll =
                new JScrollPane(historico);

        scroll.setPreferredSize(
                new Dimension(180,0)
        );

        add(scroll, BorderLayout.EAST);
        add(new JScrollPane(historico), BorderLayout.EAST);

        timer = new Timer(10, e -> {
            centesimos++;
            atualizarTempo();
        });

        iniciarBtn.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        pausarBtn.addActionListener(e -> timer.stop());

        resetarBtn.addActionListener(e -> {
            timer.stop();
            centesimos = 0;
            historico.setText("");
            atualizarTempo();
        });

        voltaBtn.addActionListener(e -> {
            historico.append(tempoLabel.getText() + "\n");
        });
        salvarBtn.addActionListener(e -> {

            try {

                java.io.FileWriter writer =
                        new java.io.FileWriter(
                                "voltas.txt"
                        );

                writer.write(
                        historico.getText()
                );

                writer.close();

                JOptionPane.showMessageDialog(
                        this,
                        "Voltas salvas!"
                );

            } catch (Exception ex) {

                ex.printStackTrace();

            }

        });

        setVisible(true);
    }

    private void atualizarTempo() {

        long horas = centesimos / 360000;

        long minutos = (centesimos % 360000) / 6000;

        long segundos = (centesimos % 6000) / 100;

        long cs = centesimos % 100;

        tempoLabel.setText(
                String.format("%02d:%02d:%02d.%02d",
                        horas,
                        minutos,
                        segundos,
                        cs)
        );
    }
    private void estilizarBotao(JButton botao) {

        botao.setFocusPainted(false);

        botao.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );
    }
}
