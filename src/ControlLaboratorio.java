import java.util.List;

/**
 * Controlador principal que orquesta las operaciones del laboratorio
 */
public class ControlLaboratorio {
    private Catalogo catalogo;

    public ControlLaboratorio() {
        this.catalogo = new Catalogo();
    }

    public void cargarEquiposIniciales() {
        FabricaEquipos factory = new FabricaEquipos();
        catalogo.cargarInicial(factory);
    }

    public List<IEquipo> listarEquipos() {
        return catalogo.listar();
    }

    public IEquipo buscarEquipo(String id) {
        return catalogo.buscar(id);
    }

    public List<IEquipo> buscarEquipoPorNombre(String nombre) {
        return catalogo.buscarPorNombre(nombre);
    }

    public void ordenarPorConsumo(boolean asc) {
        if (asc) {
            catalogo.ordenarPorConsumoAsc();
        } else {
            catalogo.ordenarPorConsumoDesc();
        }
    }

    public String detalleEquipo(IEquipo e) {
        if (e == null) {
            return "Equipo no encontrado";
        }
        return e.mostrarResumen();
    }
}

