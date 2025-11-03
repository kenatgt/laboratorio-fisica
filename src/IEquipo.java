/**
 * Interfaz que define el contrato común para todos los equipos del laboratorio
 */
public interface IEquipo {
    String getId();
    String getNombre();
    TipoEquipo getTipo();
    String getFabricante();
    double getConsumoW();
    String getResumen();
    String mostrarResumen();
}

