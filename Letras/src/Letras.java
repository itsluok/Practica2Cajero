import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Letras extends JFrame {

    private JTextArea areaTexto;
    private JButton boton;

    public Letras() {
        setTitle("Generador de Letras");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 14));

        boton = new JButton("Generar letras");

        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarPrograma();
            }
        });

        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        add(boton, BorderLayout.SOUTH);
    }

    private void ejecutarPrograma() {
        areaTexto.setText("");

        char[] letras = {'A', 'A', 'B', 'B', 'C', 'C'};

        // Mezclar letras
        for (int i = 0; i < letras.length; i++) {
            int pos = (int) (Math.random() * letras.length);
            char temp = letras[i];
            letras[i] = letras[pos];
            letras[pos] = temp;
        }

        areaTexto.append("Letras generadas aleatoriamente:\n");
        for (char c : letras) {
            areaTexto.append(c + " ");
        }
        areaTexto.append("\n\n");

        char[] vector1 = new char[2];
        char[] vector2 = new char[2];
        char[] vector3 = new char[2];

        int c1 = 0, c2 = 0, c3 = 0;
        int turno = 1;

        areaTexto.append("Asignación a vectores:\n");

        for (char letra : letras) {
            areaTexto.append("Sale la letra: " + letra + "\n");

            if (turno == 1 && c1 < 2) {
                vector1[c1++] = letra;
                turno = 2;
            } else if (turno == 2 && c2 < 2) {
                vector2[c2++] = letra;
                turno = 3;
            } else if (turno == 3 && c3 < 2) {
                vector3[c3++] = letra;
                turno = 1;
            }
        }

        areaTexto.append("\nVector 1:\n");
        for (char c : vector1) areaTexto.append(c + " ");

        areaTexto.append("\n\nVector 2:\n");
        for (char c : vector2) areaTexto.append(c + " ");

        areaTexto.append("\n\nVector 3:\n");
        for (char c : vector3) areaTexto.append(c + " ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Letras().setVisible(true);
        });
    }
}
