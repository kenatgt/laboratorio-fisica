/**
 * Representa un péndulo con encoder para mediciones de movimiento oscilatorio
 */
public class PenduloEncoder extends Equipo {
    private double longitud;
    private double frecuenciaNatural;

    public PenduloEncoder(String id, String nombre, String fabricante, double consumoW,
                          String resumen, double longitud, double frecuenciaNatural) {
        super(id, nombre, TipoEquipo.PENDULO_ENCODER, fabricante, consumoW, resumen);
        this.longitud = longitud;
        this.frecuenciaNatural = frecuenciaNatural;
    }

    public void calibrar() {
        // Método específico para calibración del péndulo
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
               String.format(" | Longitud: %.2fm | Frecuencia Natural: %.2fHz", longitud, frecuenciaNatural);
    }
}

