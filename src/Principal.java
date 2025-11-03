import javax.swing.*;

/**
 * Clase Principal - Driver del sistema de gestion del laboratorio de Fisica
 * Permite ejecutar en modo GUI (por defecto) o modo consola (con argumento -consola)
 */
public class Principal {
    public static void main(String[] args) {
        boolean modoConsola = false;

        if (args.length > 0 && args[0].equalsIgnoreCase("-consola")) {
            modoConsola = true;
        }

        if (modoConsola) {
            System.out.println("Iniciando en modo CONSOLA...\n");
            MainConsola.ejecutar();
        } else {
            System.out.println("Iniciando en modo GRAFICO...");
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println("No se pudo establecer el Look and Feel del sistema");
                }

                VistaGrafica ventana = new VistaGrafica();
                ventana.setVisible(true);

                System.out.println("==============================================");
                System.out.println("  SISTEMA DE GESTION DE LABORATORIO DE FISICA");
                System.out.println("==============================================");
                System.out.println("Interfaz grafica iniciada exitosamente.");
            });
        }
    }
}
