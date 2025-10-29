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
public class InicioFrame extends JFrame{
    public InicioFrame() {
        setTitle("La Choza Náutica - Inicio");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout(15, 15));

        // === ENCABEZADO ===
        JLabel lblTitulo = new JLabel("🍤 Bienvenido a La Choza Náutica 🍹", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(0, 102, 102));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // === IMAGEN CENTRAL (si tienes una imagen, cámbiala aquí) ===
        JLabel lblImagen = new JLabel();
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setIcon(new ImageIcon(getClass().getResource("/imagenes/choza.png"))); 
        // ⚠️ Asegúrate de tener una imagen en src/main/resources/imagenes/choza.png
        add(lblImagen, BorderLayout.CENTER);

        // === PANEL DE BOTONES ===
        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 10, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 150, 20, 150));

        JButton btnCatalogo = new JButton("📖 Ver Catálogo de Platos");
        JButton btnCarrito = new JButton("🛒 Ver Carrito");
        JButton btnSalir = new JButton("🚪 Cerrar Sesión");

        JButton[] botones = {btnCatalogo, btnCarrito, btnSalir};
        for (JButton b : botones) {
            b.setBackground(new Color(0, 153, 153));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Segoe UI", Font.BOLD, 16));
            b.setFocusPainted(false);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            panelBotones.add(b);
        }

        add(panelBotones, BorderLayout.SOUTH);

        // === ACCIONES ===
        btnCatalogo.addActionListener(e -> new CatalogoFrame().setVisible(true));

        btnCarrito.addActionListener(e -> {
            // Si no hay carrito cargado, abre uno vacío
            new CarritoFrame(new javax.swing.table.DefaultTableModel(
                new Object[][]{}, 
                new String[]{"Plato", "Cantidad", "Precio Unitario", "Subtotal"}
            )).setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    // === Método principal solo para pruebas ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InicioFrame().setVisible(true));
    }
}

