/**
 * Representa un generador de funciones para crear señales eléctricas
 */
public class GeneradorFuncion extends Equipo {
    private double frecMaxKHz;
    private double amplitudMaxV;

    public GeneradorFuncion(String id, String nombre, String fabricante, double consumoW,
                            String resumen, double frecMaxKHz, double amplitudMaxV) {
        super(id, nombre, TipoEquipo.GENERADOR_FUNCION, fabricante, consumoW, resumen);
        this.frecMaxKHz = frecMaxKHz;
        this.amplitudMaxV = amplitudMaxV;
    }

    public void generarOnda(String tipo) {
        // Método específico para generar ondas
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
               String.format(" | Frecuencia Max: %.2fKHz | Amplitud Max: %.2fV", frecMaxKHz, amplitudMaxV);
    }
}

