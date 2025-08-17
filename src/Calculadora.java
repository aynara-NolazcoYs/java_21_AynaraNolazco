import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculadora extends JFrame implements ActionListener {
    private JTextField campoTexto;
    private double num1, num2, resultado;
    private String operador;

    public Calculadora() {
        setTitle("Calculadora");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        campoTexto = new JTextField();
        campoTexto.setFont(new Font("Arial", Font.BOLD, 24));
        campoTexto.setHorizontalAlignment(JTextField.RIGHT);
        add(campoTexto, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 4));

        String[] botones = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "√", "+",
                "C", "=", "", ""
        };

        for (String texto : botones) {
            if (!texto.equals("")) {
                JButton boton = new JButton(texto);
                boton.setFont(new Font("Arial", Font.BOLD, 20));
                boton.addActionListener(this);
                panelBotones.add(boton);
            } else {
                panelBotones.add(new JLabel()); // Espacio vacío
            }
        }

        add(panelBotones, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("[0-9]") || comando.equals(".")) {
            campoTexto.setText(campoTexto.getText() + comando);
        } else if (comando.equals("C")) {
            campoTexto.setText("");
            num1 = num2 = resultado = 0;
            operador = "";
        } else if (comando.equals("=")) {
            num2 = Double.parseDouble(campoTexto.getText());
            switch (operador) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        JOptionPane.showMessageDialog(this, "Error: División por cero");
                        return;
                    }
                    break;
            }
            campoTexto.setText(String.valueOf(resultado));
        } else if (comando.equals("√")) {
            num1 = Double.parseDouble(campoTexto.getText());
            if (num1 >= 0) {
                resultado = Math.sqrt(num1);
                campoTexto.setText(String.valueOf(resultado));
            } else {
                JOptionPane.showMessageDialog(this, "Error: Raíz de número negativo");
            }
        } else { // Operadores + - * /
            num1 = Double.parseDouble(campoTexto.getText());
            operador = comando;
            campoTexto.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Calculadora().setVisible(true);
        });
    }
}
