import java.awt.*;
import javax.swing.*;

public class CalculadoraGUI extends JFrame {

    private JTextField campo1;
    private JTextField campo2;
    private JLabel resultado;

    public CalculadoraGUI() {
        setTitle("Calculadora Java");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campo1 = new JTextField(10);
        campo2 = new JTextField(10);
        resultado = new JLabel("Resultado: ");

        JButton soma = new JButton("+");
        JButton sub = new JButton("-");
        JButton mult = new JButton("×");
        JButton div = new JButton("÷");

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(5, 2, 5, 5));

        painel.add(new JLabel("Número 1:"));
        painel.add(campo1);
        painel.add(new JLabel("Número 2:"));
        painel.add(campo2);

        painel.add(soma);
        painel.add(sub);
        painel.add(mult);
        painel.add(div);

        painel.add(resultado);

        add(painel);

        soma.addActionListener(e -> calcular("+"));
        sub.addActionListener(e -> calcular("-"));
        mult.addActionListener(e -> calcular("*"));
        div.addActionListener(e -> calcular("/"));
    }

    private void calcular(String operacao) {
        try {
            double n1 = Double.parseDouble(campo1.getText());
            double n2 = Double.parseDouble(campo2.getText());
            double res = 0;

            switch (operacao) {
                case "+" -> res = n1 + n2;
                case "-" -> res = n1 - n2;
                case "*" -> res = n1 * n2;
                case "/" -> {
                    if (n2 == 0) {
                        resultado.setText("Erro: divisão por zero");
                        return;
                    }
                    res = n1 / n2;
                }
            }

            resultado.setText("Resultado: " + res);
        } catch (NumberFormatException ex) {
            resultado.setText("Digite apenas números!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraGUI().setVisible(true);
        });
    }
}
