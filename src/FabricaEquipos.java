/**
 * Factory para la creación de equipos del laboratorio
 * Centraliza la lógica de construcción de objetos
 */
public class FabricaEquipos {

    public PenduloEncoder crearPendulo(String id, String nombre, String fabricante,
                                       double w, String res, double L, double f0) {
        return new PenduloEncoder(id, nombre, fabricante, w, res, L, f0);
    }

    public Fotopuerta crearFotopuerta(String id, String nombre, String fabricante,
                                      double w, String res, double rango, double trUs) {
        return new Fotopuerta(id, nombre, fabricante, w, res, rango, trUs);
    }

    public Osciloscopio crearOsciloscopio(String id, String nombre, String fabricante,
                                          double w, String res, int canales, double fsMHz) {
        return new Osciloscopio(id, nombre, fabricante, w, res, canales, fsMHz);
    }

    public GeneradorFuncion crearGenerador(String id, String nombre, String fabricante,
                                           double w, String res, double fMax, double aMax) {
        return new GeneradorFuncion(id, nombre, fabricante, w, res, fMax, aMax);
    }

    public Simulador crearSimulador(String id, String nombre, String fabricante,
                                    double w, String res, String modelo, String version) {
        return new Simulador(id, nombre, fabricante, w, res, modelo, version);
    }
}

