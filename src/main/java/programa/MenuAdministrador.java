/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
/**
 *
 * @author MARIA SOFIA
 */
public class MenuAdministrador extends JFrame{
   public MenuAdministrador() {
       setTitle("Panel Administrador - La Choza Náutica");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // === Título principal ===
        JLabel lblTitulo = new JLabel("Bienvenido, Administrador", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0, 102, 102));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // === Panel central con botones ===
        JPanel panelCentral = new JPanel(new GridLayout(2, 2, 20, 20));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton btnCatalogo = new JButton("📖 Ver Catálogo de Platos");
        JButton btnReportes = new JButton("📊 Ver Reportes");
        JButton btnGestionPedidos = new JButton("📝 Registrar Pedido");
        JButton btnCerrarSesion = new JButton("🚪 Cerrar Sesión");

        JButton[] botones = {btnCatalogo, btnReportes, btnGestionPedidos, btnCerrarSesion};
        for (JButton b : botones) {
            b.setBackground(new Color(0, 153, 153));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Segoe UI", Font.BOLD, 16));
            b.setFocusPainted(false);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            panelCentral.add(b);
        }

        add(panelCentral, BorderLayout.CENTER);

        // === Acciones de botones ===

        // Abrir Catálogo
        btnCatalogo.addActionListener(e -> new CatalogoFrame().setVisible(true));

        // Reportes (simulado)
        btnReportes.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "📊 Reportes aún en desarrollo...", 
                    "Módulo en construcción", JOptionPane.INFORMATION_MESSAGE)
        );

        // Registrar pedido (simulado)
        btnGestionPedidos.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "📝 Registro de pedidos pronto disponible.", 
                    "Módulo en construcción", JOptionPane.INFORMATION_MESSAGE)
        );

        // Cerrar sesión
        btnCerrarSesion.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }
}