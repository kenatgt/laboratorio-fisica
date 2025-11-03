import java.util.List;
import java.util.Scanner;

/**
 * Clase MainConsola - Version de consola del sistema (llamada por Principal)
 */
public class MainConsola {
    public static void ejecutar() {
        ControlLaboratorio control = new ControlLaboratorio();
        VistaConsola vista = new VistaConsola();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("  SISTEMA DE GESTION DE LABORATORIO DE FISICA");
        System.out.println("==============================================");
        System.out.println("Cargando catalogo inicial de equipos...");

        control.cargarEquiposIniciales();

        System.out.println("Catalogo cargado exitosamente.");
        System.out.println();

        boolean continuar = true;
        int opcion;

        do {
            System.out.println("========== MENU PRINCIPAL ==========");
            System.out.println("1. Visualizar listado completo de equipos");
            System.out.println("2. Consultar equipo por ID");
            System.out.println("3. Buscar equipos por nombre");
            System.out.println("4. Ordenar catalogo por consumo (Ascendente)");
            System.out.println("5. Ordenar catalogo por consumo (Descendente)");
            System.out.println("6. Salir");
            System.out.println("====================================");
            System.out.print("Seleccione una opcion: ");

            opcion = leerOpcion(scanner);

            switch (opcion) {
                case 1:
                    List<IEquipo> equipos = control.listarEquipos();
                    System.out.println(vista.formatearListado(equipos));
                    break;

                case 2:
                    System.out.print("Ingrese el ID del equipo: ");
                    String id = scanner.nextLine();
                    IEquipo equipo = control.buscarEquipo(id);
                    System.out.println(vista.formatearDetalle(equipo));
                    break;

                case 3:
                    System.out.print("Ingrese el nombre o parte del nombre del equipo: ");
                    String nombre = scanner.nextLine();
                    List<IEquipo> resultados = control.buscarEquipoPorNombre(nombre);
                    if (resultados.isEmpty()) {
                        System.out.println("\nNo se encontraron equipos con ese nombre.\n");
                    } else {
                        System.out.println(vista.formatearListado(resultados));
                    }
                    break;

                case 4:
                    control.ordenarPorConsumo(true);
                    System.out.println("\nCatalogo ordenado por consumo ascendente.\n");
                    List<IEquipo> equiposAsc = control.listarEquipos();
                    System.out.println(vista.formatearListado(equiposAsc));
                    break;

                case 5:
                    control.ordenarPorConsumo(false);
                    System.out.println("\nCatalogo ordenado por consumo descendente.\n");
                    List<IEquipo> equiposDesc = control.listarEquipos();
                    System.out.println(vista.formatearListado(equiposDesc));
                    break;

                case 6:
                    continuar = false;
                    System.out.println("\nGracias por usar el sistema de gestion del laboratorio.");
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("\nOpcion invalida. Por favor intente nuevamente.\n");
                    break;
            }

        } while (continuar);

        scanner.close();
    }

    private static int leerOpcion(Scanner scanner) {
        int opcion = -1;
        if (scanner.hasNextInt()) {
            opcion = scanner.nextInt();
            scanner.nextLine();
        } else {
            scanner.nextLine();
        }
        return opcion;
    }
}

