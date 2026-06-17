import javax.swing.*;
import java.awt.*;

public class TimerRegressivo extends JFrame {

    private JLabel tempoLabel;

    private JTextField minutosField;

    private JButton iniciarBtn;
    private JButton pausarBtn;
    private JButton resetarBtn;

    private Timer timer;

    private int segundosRestantes;
    private int valorInicial;

    public TimerRegressivo() {

        setTitle("Timer Regressivo");

        setSize(500,250);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                new Color(30,30,30)
        );

        tempoLabel = new JLabel(
                "00:00",
                SwingConstants.CENTER
        );

        tempoLabel.setFont(
                new Font(
                        "Consolas",
                        Font.BOLD,
                        50
                )
        );

        tempoLabel.setForeground(Color.WHITE);

        minutosField = new JTextField(5);

        iniciarBtn = new JButton("Iniciar");
        pausarBtn = new JButton("Pausar");
        resetarBtn = new JButton("Resetar");

        JPanel topo = new JPanel();

        topo.add(new JLabel("Minutos:"));
        topo.add(minutosField);

        JPanel botoes = new JPanel();

        botoes.add(iniciarBtn);
        botoes.add(pausarBtn);
        botoes.add(resetarBtn);

        add(topo, BorderLayout.NORTH);
        add(tempoLabel, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        timer = new Timer(1000, e -> {

            segundosRestantes--;

            atualizarTela();

            if(segundosRestantes <= 0){

                timer.stop();
                Alarme.tocar();
                JOptionPane.showMessageDialog(
                        this,
                        "Tempo encerrado!"
                );

            }

        });

        iniciarBtn.addActionListener(
                e -> iniciar()
        );

        pausarBtn.addActionListener(
                e -> timer.stop()
        );

        resetarBtn.addActionListener(e -> {

            timer.stop();

            segundosRestantes = valorInicial;

            atualizarTela();

        });

        setVisible(true);
    }

    private void iniciar(){

        if(!timer.isRunning()){

            if(segundosRestantes == 0){

                int minutos =
                        Integer.parseInt(
                                minutosField.getText()
                        );

                segundosRestantes =
                        minutos * 60;

                valorInicial =
                        segundosRestantes;
            }

            timer.start();
        }

    }

    private void atualizarTela(){

        int minutos =
                segundosRestantes / 60;

        int segundos =
                segundosRestantes % 60;

        tempoLabel.setText(
                String.format(
                        "%02d:%02d",
                        minutos,
                        segundos
                )
        );

    }

}