/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package programa;
import javax.swing.UIManager;
/**
 *
 * @author MARIA SOFIA
 */
public class Principal {

    public static void main(String[] args) {
        try {
            // Aplica un estilo visual incluido en Java (no necesita .jar externo)
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("No se pudo aplicar Nimbus: " + e.getMessage());
        }

        // Abre el login directamente al ejecutar el programa
        new LoginFrame().setVisible(true);
    }
}
    

