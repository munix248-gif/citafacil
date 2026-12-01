package mx.itesi.citafacil;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import mx.itesi.citafacil.vista.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Si falla, se usa el aspecto por defecto de Swing
            }
            new VentanaPrincipal().setVisible(true);
        });
    }
}
