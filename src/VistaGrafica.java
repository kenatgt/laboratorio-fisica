import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Vista grafica con Swing para el sistema de laboratorio
 */
public class VistaGrafica extends JFrame {
    private ControlLaboratorio control;
    private JTable tablaEquipos;
    private DefaultTableModel modeloTabla;
    private JTextArea areaDetalle;
    private JTextField txtBuscar;

    public VistaGrafica() {
        control = new ControlLaboratorio();
        control.cargarEquiposIniciales();

        setTitle("Sistema de Gestion de Laboratorio de Fisica");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();
        cargarDatosTabla();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("SISTEMA DE GESTION DE LABORATORIO DE FISICA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(800);

        JPanel panelIzquierdo = crearPanelTabla();
        JPanel panelDerecho = crearPanelDetalle();

        splitPane.setLeftComponent(panelIzquierdo);
        splitPane.setRightComponent(panelDerecho);

        panelPrincipal.add(splitPane, BorderLayout.CENTER);
        panelPrincipal.add(crearPanelBotones(), BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Catalogo de Equipos"));

        String[] columnas = {"ID", "Nombre", "Tipo", "Fabricante", "Consumo (W)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEquipos = new JTable(modeloTabla);
        tablaEquipos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaEquipos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDetalleSeleccionado();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaEquipos);
        panel.add(scrollTabla, BorderLayout.CENTER);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(20);
        panelBusqueda.add(txtBuscar);

        JButton btnBuscarID = new JButton("Por ID");
        btnBuscarID.addActionListener(e -> buscarPorID());
        panelBusqueda.add(btnBuscarID);

        JButton btnBuscarNombre = new JButton("Por Nombre");
        btnBuscarNombre.addActionListener(e -> buscarPorNombre());
        panelBusqueda.add(btnBuscarNombre);

        JButton btnMostrarTodo = new JButton("Mostrar Todo");
        btnMostrarTodo.addActionListener(e -> cargarDatosTabla());
        panelBusqueda.add(btnMostrarTodo);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        return panel;
    }

    private JPanel crearPanelDetalle() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Detalle del Equipo"));

        areaDetalle = new JTextArea();
        areaDetalle.setEditable(false);
        areaDetalle.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaDetalle.setLineWrap(true);
        areaDetalle.setWrapStyleWord(true);

        JScrollPane scrollDetalle = new JScrollPane(areaDetalle);
        panel.add(scrollDetalle, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton btnOrdenAsc = new JButton("Ordenar por Consumo Ascendente");
        btnOrdenAsc.addActionListener(e -> ordenarAscendente());
        panel.add(btnOrdenAsc);

        JButton btnOrdenDesc = new JButton("Ordenar por Consumo Descendente");
        btnOrdenDesc.addActionListener(e -> ordenarDescendente());
        panel.add(btnOrdenDesc);

        JButton btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> System.exit(0));
        panel.add(btnSalir);

        return panel;
    }

    private void cargarDatosTabla() {
        modeloTabla.setRowCount(0);
        List<IEquipo> equipos = control.listarEquipos();
        for (IEquipo equipo : equipos) {
            Object[] fila = {
                equipo.getId(),
                equipo.getNombre(),
                equipo.getTipo(),
                equipo.getFabricante(),
                String.format("%.2f", equipo.getConsumoW())
            };
            modeloTabla.addRow(fila);
        }
        areaDetalle.setText("Seleccione un equipo de la tabla para ver sus detalles completos.");
    }

    private void mostrarDetalleSeleccionado() {
        int filaSeleccionada = tablaEquipos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            String id = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
            IEquipo equipo = control.buscarEquipo(id);
            if (equipo != null) {
                areaDetalle.setText(formatearDetalle(equipo));
            }
        }
    }

    private String formatearDetalle(IEquipo equipo) {
        return "========== DETALLE DEL EQUIPO ==========\n\n" +
               equipo.mostrarResumen() +
               "\n\n========================================";
    }

    private void buscarPorID() {
        String id = txtBuscar.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID para buscar",
                "Busqueda", JOptionPane.WARNING_MESSAGE);
            return;
        }

        IEquipo equipo = control.buscarEquipo(id);
        if (equipo != null) {
            modeloTabla.setRowCount(0);
            Object[] fila = {
                equipo.getId(),
                equipo.getNombre(),
                equipo.getTipo(),
                equipo.getFabricante(),
                String.format("%.2f", equipo.getConsumoW())
            };
            modeloTabla.addRow(fila);
            areaDetalle.setText(formatearDetalle(equipo));
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro un equipo con ese ID",
                "Busqueda", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void buscarPorNombre() {
        String nombre = txtBuscar.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre para buscar",
                "Busqueda", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<IEquipo> resultados = control.buscarEquipoPorNombre(nombre);
        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron equipos con ese nombre",
                "Busqueda", JOptionPane.INFORMATION_MESSAGE);
        } else {
            modeloTabla.setRowCount(0);
            for (IEquipo equipo : resultados) {
                Object[] fila = {
                    equipo.getId(),
                    equipo.getNombre(),
                    equipo.getTipo(),
                    equipo.getFabricante(),
                    String.format("%.2f", equipo.getConsumoW())
                };
                modeloTabla.addRow(fila);
            }
            areaDetalle.setText("Se encontraron " + resultados.size() + " equipo(s).\nSeleccione uno para ver detalles.");
        }
    }

    private void ordenarAscendente() {
        control.ordenarPorConsumo(true);
        cargarDatosTabla();
        JOptionPane.showMessageDialog(this, "Catalogo ordenado por consumo ascendente",
            "Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void ordenarDescendente() {
        control.ordenarPorConsumo(false);
        cargarDatosTabla();
        JOptionPane.showMessageDialog(this, "Catalogo ordenado por consumo descendente",
            "Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }
}

