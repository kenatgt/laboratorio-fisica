/**
 * Representa un osciloscopio para medición de señales eléctricas
 */
public class Osciloscopio extends Equipo {
    private int canales;
    private double fMuestreoMHz;

    public Osciloscopio(String id, String nombre, String fabricante, double consumoW,
                        String resumen, int canales, double fMuestreoMHz) {
        super(id, nombre, TipoEquipo.OSCILOSCOPIO, fabricante, consumoW, resumen);
        this.canales = canales;
        this.fMuestreoMHz = fMuestreoMHz;
    }

    public void medirSenal() {
        // Método específico para medir señales
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
               String.format(" | Canales: %d | Frecuencia Muestreo: %.2fMHz", canales, fMuestreoMHz);
    }
}

