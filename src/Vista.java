import java.util.List;

/**
 * Interfaz que define el contrato para las vistas del sistema
 */
public interface Vista {
    void renderListado(List<IEquipo> items);
    void renderDetalle(IEquipo e);
    void mostrarMensaje(String msg);
}

