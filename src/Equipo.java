/**
 * Clase abstracta base que representa un equipo del laboratorio
 * Implementa IEquipo y Comparable para permitir polimorfismo y ordenamiento
 */
public abstract class Equipo implements IEquipo, Comparable<Object> {
    private String id;
    private String nombre;
    private TipoEquipo tipo;
    private String fabricante;
    private double consumoW;
    private String resumen;

    public Equipo(String id, String nombre, TipoEquipo tipo, String fabricante, double consumoW, String resumen) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fabricante = fabricante;
        this.consumoW = consumoW;
        this.resumen = resumen;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public TipoEquipo getTipo() {
        return tipo;
    }

    @Override
    public String getFabricante() {
        return fabricante;
    }

    @Override
    public double getConsumoW() {
        return consumoW;
    }

    public void setConsumoW(double consumoW) {
        this.consumoW = consumoW;
    }

    @Override
    public String getResumen() {
        return resumen;
    }

    @Override
    public String mostrarResumen() {
        return String.format("ID: %s | Nombre: %s | Tipo: %s | Fabricante: %s | Consumo: %.2fW | Resumen: %s",
                id, nombre, tipo, fabricante, consumoW, resumen);
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Equipo)) return false;
        Equipo other = (Equipo) obj;
        return id.equals(other.id);
    }

    @Override
    public int compareTo(Object o) {
        if (o instanceof Equipo) {
            Equipo otro = (Equipo) o;
            return Double.compare(this.consumoW, otro.consumoW);
        }
        return 0;
    }
}

