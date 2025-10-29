/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author MARIA SOFIA
 */
public class PagoFrame extends JFrame{
   public PagoFrame(double total) {
        setTitle("Procesar Pago - La Choza Náutica");
        setSize(450, 420);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout(10, 10));

        // === TÍTULO SUPERIOR ===
        JLabel lblTitulo = new JLabel("💳 Procesar Pago", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0, 102, 102));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // === PANEL CENTRAL ===
        JPanel panelCentro = new JPanel();
        panelCentro.setBackground(Color.WHITE);
        panelCentro.setLayout(new GridLayout(6, 1, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        JLabel lblSeleccion = new JLabel("Seleccione el método de pago:");
        lblSeleccion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelCentro.add(lblSeleccion);

        // === OPCIONES DE PAGO ===
        ButtonGroup grupoPago = new ButtonGroup();
        JRadioButton rbEfectivo = new JRadioButton("💵 Efectivo");
        JRadioButton rbTarjeta = new JRadioButton("💳 Tarjeta de Crédito / Débito");
        JRadioButton rbYape = new JRadioButton("📱 Yape");
        JRadioButton rbPlin = new JRadioButton("📱 Plin");

        rbEfectivo.setBackground(Color.WHITE);
        rbTarjeta.setBackground(Color.WHITE);
        rbYape.setBackground(Color.WHITE);
        rbPlin.setBackground(Color.WHITE);

        grupoPago.add(rbEfectivo);
        grupoPago.add(rbTarjeta);
        grupoPago.add(rbYape);
        grupoPago.add(rbPlin);

        panelCentro.add(rbEfectivo);
        panelCentro.add(rbTarjeta);
        panelCentro.add(rbYape);
        panelCentro.add(rbPlin);

        // === CAMPO DE PAGO SIMULADO ===
        JPanel panelMonto = new JPanel(new BorderLayout());
        panelMonto.setBackground(Color.WHITE);
        JLabel lblMonto = new JLabel("Total a pagar: S/. " + total, SwingConstants.CENTER);
        lblMonto.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblMonto.setForeground(new Color(0, 102, 102));
        panelMonto.add(lblMonto, BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);
        add(panelMonto, BorderLayout.NORTH);

        // === BOTÓN FINAL ===
        JButton btnConfirmar = new JButton("✅ Confirmar Pago");
        btnConfirmar.setBackground(new Color(0, 153, 153));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnConfirmar.addActionListener(e -> {
            String metodoSeleccionado = "";
            if (rbEfectivo.isSelected()) metodoSeleccionado = "Efectivo";
            else if (rbTarjeta.isSelected()) metodoSeleccionado = "Tarjeta";
            else if (rbYape.isSelected()) metodoSeleccionado = "Yape";
            else if (rbPlin.isSelected()) metodoSeleccionado = "Plin";

            if (metodoSeleccionado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un método de pago antes de continuar.");
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "✅ Pago procesado exitosamente.\nMétodo: " + metodoSeleccionado +
                    "\nMonto: S/. " + total +
                    "\n\nGracias por su pedido 🍽️\nLa Choza Náutica - Ica",
                    "Pago confirmado",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        JPanel panelSur = new JPanel();
        panelSur.setBackground(Color.WHITE);
        panelSur.add(btnConfirmar);
        add(panelSur, BorderLayout.SOUTH);
    }
}
