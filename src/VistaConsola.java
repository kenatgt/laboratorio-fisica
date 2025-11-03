import java.util.List;

/**
 * Vista de consola para la interacción con el usuario
 * Retorna Strings formateados sin realizar prints directamente
 */
public class VistaConsola implements Vista {

    @Override
    public void renderListado(List<IEquipo> items) {
        // No hace nada aqui, solo retorna string
    }

    @Override
    public void renderDetalle(IEquipo e) {
        // No hace nada aqui, solo retorna string
    }

    @Override
    public void mostrarMensaje(String msg) {
        // No hace nada aqui, solo retorna string
    }

    public String formatearListado(List<IEquipo> items) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== CATALOGO DE EQUIPOS ==========\n");
        if (items.isEmpty()) {
            sb.append("No hay equipos registrados.\n");
        } else {
            for (int i = 0; i < items.size(); i++) {
                sb.append((i + 1) + ". " + items.get(i).mostrarResumen() + "\n");
            }
        }
        sb.append("==========================================\n");
        return sb.toString();
    }

    public String formatearDetalle(IEquipo e) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== DETALLE DEL EQUIPO ==========\n");
        if (e == null) {
            sb.append("Equipo no encontrado.\n");
        } else {
            sb.append(e.mostrarResumen() + "\n");
        }
        sb.append("========================================\n");
        return sb.toString();
    }
}
