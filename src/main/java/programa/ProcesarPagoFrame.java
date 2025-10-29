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
public class ProcesarPagoFrame extends JFrame{
     public ProcesarPagoFrame(double total) {
     setTitle("Procesar Pago - La Choza Náutica");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // === Resumen del pedido ===
        JTextArea resumen = new JTextArea(
                "Resumen del pedido:\n\n" +
                "- Lomo Saltado (1) S/.26.00\n" +
                "- Ceviche Mixto (2) S/.50.00\n\n" +
                "---------------------------------\n" +
                "Total a pagar: S/. " + total
        );
        resumen.setEditable(false);
        resumen.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(new JScrollPane(resumen), BorderLayout.CENTER);

        // === Métodos de pago ===
        String[] metodos = {"Efectivo", "Tarjeta", "Yape", "Plin"};
        JComboBox<String> cmbPago = new JComboBox<>(metodos);
        cmbPago.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel lblMetodo = new JLabel("Seleccione método de pago:");
        lblMetodo.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel panelPago = new JPanel(new GridLayout(2, 1, 5, 5));
        panelPago.setBackground(Color.WHITE);
        panelPago.add(lblMetodo);
        panelPago.add(cmbPago);
        add(panelPago, BorderLayout.NORTH);

        // === Botones inferiores ===
        JButton btnConfirmar = new JButton("Confirmar Pago");
        JButton btnCancelar = new JButton("Cancelar");

        btnConfirmar.setBackground(new Color(0, 153, 102));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnCancelar.setBackground(new Color(204, 0, 0));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(btnConfirmar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        // === Acción de los botones ===
        btnConfirmar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                    "Pago confirmado con método: " + cmbPago.getSelectedItem() +
                    "\nGracias por su pedido 💙",
                    "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        btnCancelar.addActionListener(e -> dispose());
    }
}

