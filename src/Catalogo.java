import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Catálogo que almacena y gestiona todos los equipos del laboratorio
 */
public class Catalogo {
    private List<IEquipo> items;

    public Catalogo() {
        this.items = new ArrayList<>();
    }

    public void cargarInicial(FabricaEquipos factory) {
        agregar(factory.crearPendulo("P001", "Pendulo Simple Digital", "PhysLab Inc",
                15.5, "Encoder de alta precision, calibrado 2025-10", 1.2, 0.45));

        agregar(factory.crearPendulo("P002", "Pendulo de Torsion", "MecaTech",
                12.0, "Sistema con amortiguador ajustable", 0.8, 0.62));

        agregar(factory.crearFotopuerta("F001", "Fotopuerta IR Dual", "OptoSense",
                8.3, "Doble haz infrarrojo, precision +/-0.1ms", 5.0, 0.05));

        agregar(factory.crearFotopuerta("F002", "Fotopuerta Laser", "OptoSense",
                10.5, "Sistema laser de alta velocidad", 10.0, 0.02));

        agregar(factory.crearOsciloscopio("O001", "Osciloscopio Digital", "TekWave",
                45.0, "Pantalla LCD, memoria profunda", 4, 100.0));

        agregar(factory.crearOsciloscopio("O002", "Osciloscopio USB", "TekWave",
                25.0, "Portatil, conexion USB", 2, 50.0));

        agregar(factory.crearGenerador("G001", "Generador Multifuncion", "SignalGen Pro",
                30.0, "Ondas senoidal, cuadrada y triangular", 2000.0, 20.0));

        agregar(factory.crearGenerador("G002", "Generador DDS", "SignalGen Pro",
                22.0, "Sintesis digital directa", 5000.0, 10.0));

        agregar(factory.crearSimulador("S001", "PhysSim Pro", "VirtualLab",
                5.0, "Simulacion de mecanica clasica", "Movimiento Armonico", "3.2.1"));

        agregar(factory.crearSimulador("S002", "WaveLab Virtual", "VirtualLab",
                6.5, "Simulacion de ondas y optica", "Ondas Electromagneticas", "2.8.0"));
    }

    public void agregar(IEquipo e) {
        items.add(e);
    }

    public List<IEquipo> listar() {
        return new ArrayList<>(items);
    }

    public IEquipo buscar(String id) {
        for (IEquipo e : items) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    public List<IEquipo> buscarPorNombre(String nombre) {
        List<IEquipo> resultados = new ArrayList<>();
        for (IEquipo e : items) {
            if (e.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(e);
            }
        }
        return resultados;
    }

    public void ordenarPorConsumoAsc() {
        Collections.sort((List<Equipo>)(List<?>) items);
    }

    public void ordenarPorConsumoDesc() {
        Collections.sort((List<Equipo>)(List<?>) items, new Comparator<Equipo>() {
            @Override
            public int compare(Equipo e1, Equipo e2) {
                return Double.compare(e2.getConsumoW(), e1.getConsumoW());
            }
        });
    }
}

