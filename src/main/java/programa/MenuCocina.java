/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
/**
 *
 * @author MARIA SOFIA
 */
public class MenuCocina extends JFrame{
      public MenuCocina() {
        setTitle("Panel Cocina - La Choza Náutica");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("👨‍🍳 Bienvenido, Cocina", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl.setForeground(new Color(0, 102, 102));

        add(lbl);
    }
}
