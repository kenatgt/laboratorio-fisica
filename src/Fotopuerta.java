/**
 * Representa una fotopuerta para detección de paso de objetos
 */
public class Fotopuerta extends Equipo {
    private double rangoDeteccionCm;
    private double tiempoRespuestaUs;

    public Fotopuerta(String id, String nombre, String fabricante, double consumoW,
                      String resumen, double rangoDeteccionCm, double tiempoRespuestaUs) {
        super(id, nombre, TipoEquipo.FOTOPUERTA, fabricante, consumoW, resumen);
        this.rangoDeteccionCm = rangoDeteccionCm;
        this.tiempoRespuestaUs = tiempoRespuestaUs;
    }

    public void activar() {
        // Método específico para activar la fotopuerta
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
               String.format(" | Rango: %.2fcm | Tiempo Respuesta: %.2fus", rangoDeteccionCm, tiempoRespuestaUs);
    }
}

