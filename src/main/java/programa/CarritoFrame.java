/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author MARIA SOFIA
 */
public class CarritoFrame extends JFrame{
     private DefaultTableModel modelo;

    public CarritoFrame(DefaultTableModel modeloCarrito) {
        this.modelo = modeloCarrito;

        setTitle("Carrito de Compras - La Choza Náutica");
        setSize(650, 380);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("🧾 Carrito de Compras", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(0, 102, 102));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabla.setRowHeight(26);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // Calcular total
        double total = 0;
        for (int i = 0; i < modelo.getRowCount(); i++) {
            total += (double) modelo.getValueAt(i, 3);
        }

        JLabel lblTotal = new JLabel("Total: S/. " + String.format("%.2f", total), SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnPagar = new JButton("💳 Proceder al Pago");
        btnPagar.setBackground(new Color(0, 153, 153));
        btnPagar.setForeground(Color.WHITE);
        btnPagar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPagar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Acción para abrir la ventana de pago
        double totalFinal = total;
        btnPagar.addActionListener(e -> {
            PagoFrame pago = new PagoFrame(totalFinal);
            pago.setVisible(true);
        });

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.add(lblTotal, BorderLayout.CENTER);
        panelInferior.add(btnPagar, BorderLayout.EAST);

        add(panelInferior, BorderLayout.SOUTH);
    }
}

