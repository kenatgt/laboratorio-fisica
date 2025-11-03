/**
 * Representa un simulador de software para experimentos virtuales
 */
public class Simulador extends Equipo {
    private String modeloFisico;
    private String version;

    public Simulador(String id, String nombre, String fabricante, double consumoW,
                     String resumen, String modeloFisico, String version) {
        super(id, nombre, TipoEquipo.SIMULADOR, fabricante, consumoW, resumen);
        this.modeloFisico = modeloFisico;
        this.version = version;
    }

    public void iniciarSimulacion() {
        // Método específico para iniciar simulaciones
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
               String.format(" | Modelo: %s | Version: %s", modeloFisico, version);
    }
}

