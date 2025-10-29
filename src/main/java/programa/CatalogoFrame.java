/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programa;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author MARIA SOFIA
 */
public class CatalogoFrame extends JFrame{
       private JTable tablaPlatos;
    private DefaultTableModel modelo;
    private static DefaultTableModel carritoModelo; // Compartido con CarritoFrame

    public CatalogoFrame() {
        setTitle("Catálogo de Platos - La Choza Náutica");
        setSize(700, 420);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout(10, 10));

        // === Título ===
        JLabel lblTitulo = new JLabel("🍽️ Catálogo de Platos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0, 102, 102));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // === Tabla de platos ===
        String[] columnas = {"Plato", "Precio (S/.)"};
        Object[][] datos = {
            {"Ceviche Mixto", 24.00},
            {"Pollo Saltado", 19.00},
            {"Arroz con Mariscos", 24.00},
            {"Jalea Mixta", 28.00},
            {"Limonada 1L", 12.00}
        };

        modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No se permite editar
            }
        };

        tablaPlatos = new JTable(modelo);
        tablaPlatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaPlatos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaPlatos.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaPlatos);
        add(scroll, BorderLayout.CENTER);

        // === Botones ===
        JButton btnAgregar = new JButton("🛒 Agregar al Carrito");
        JButton btnVerCarrito = new JButton("🧾 Ver Carrito");
        JButton btnVolver = new JButton("⬅ Volver");

        JButton[] botones = {btnAgregar, btnVerCarrito, btnVolver};
        for (JButton b : botones) {
            b.setBackground(new Color(0, 153, 153));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Segoe UI", Font.BOLD, 14));
            b.setFocusPainted(false);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnVerCarrito);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.SOUTH);

        // === Crear modelo del carrito si no existe ===
        if (carritoModelo == null) {
            carritoModelo = new DefaultTableModel(new Object[]{"Plato", "Cantidad", "Precio Unitario", "Subtotal"}, 0);
        }

        // === Acción: agregar al carrito ===
        btnAgregar.addActionListener(e -> {
            int fila = tablaPlatos.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un plato para agregar al carrito.");
                return;
            }

            String nombre = (String) modelo.getValueAt(fila, 0);
            double precio = (double) modelo.getValueAt(fila, 1);

            boolean encontrado = false;
            for (int i = 0; i < carritoModelo.getRowCount(); i++) {
                if (carritoModelo.getValueAt(i, 0).equals(nombre)) {
                    int cantidad = (int) carritoModelo.getValueAt(i, 1) + 1;
                    carritoModelo.setValueAt(cantidad, i, 1);
                    carritoModelo.setValueAt(precio * cantidad, i, 3);
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                carritoModelo.addRow(new Object[]{nombre, 1, precio, precio});
            }

            JOptionPane.showMessageDialog(this, "✅ Plato agregado al carrito.");
        });

        // === Acción: ver carrito ===
        btnVerCarrito.addActionListener(e -> {
            CarritoFrame carrito = new CarritoFrame(carritoModelo);
            carrito.setVisible(true);
        });

        // === Acción: volver ===
        btnVolver.addActionListener(e -> dispose());
    }
}
