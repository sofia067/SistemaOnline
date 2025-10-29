/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author MARIA SOFIA
 */
public class Estilos {
     public static final Color AZUL_MARINO = new Color(0, 46, 93);
    public static final Color CELESTE = new Color(0, 119, 182);
    public static final Color DORADO = new Color(212, 175, 55);
    public static final Color BLANCO = Color.WHITE;

    public static JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(CELESTE);
        b.setForeground(BLANCO);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8,16,8,16));
        return b;
    }

    public static JPanel encabezado(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AZUL_MARINO);
        JLabel lbl = new JLabel(titulo, SwingConstants.CENTER);
        lbl.setForeground(BLANCO);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(lbl, BorderLayout.CENTER);
        return panel;
    }
}

