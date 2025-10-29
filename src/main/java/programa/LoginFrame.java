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
public class LoginFrame extends JFrame{
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;

    public LoginFrame() {
        setTitle("La Choza Náutica - Login");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,1,10,10));

        JLabel lblTitulo = new JLabel("Inicio de Sesión", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(lblTitulo);

        txtUsuario = new JTextField();
        txtUsuario.setBorder(BorderFactory.createTitledBorder("Usuario"));
        add(txtUsuario);

        txtContrasena = new JPasswordField();
        txtContrasena.setBorder(BorderFactory.createTitledBorder("Contraseña"));
        add(txtContrasena);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> autenticar());
        add(btnIngresar);
    }

    private void autenticar() {
        String user = txtUsuario.getText();
        String pass = new String(txtContrasena.getPassword());

        if (user.equals("admin") && pass.equals("123")) {
            new MenuAdministrador().setVisible(true);
        } else if (user.equals("cocina") && pass.equals("123")) {
            new MenuCocina().setVisible(true);
        } else if (user.equals("delivery") && pass.equals("123")) {
            new MenuDelivery().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
        dispose();
    }
}

