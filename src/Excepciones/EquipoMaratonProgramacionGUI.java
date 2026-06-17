package Excepciones;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.border.TitledBorder;

/**
 * Interfaz gráfica de usuario (Swing) que reutiliza las clases
 * EquipoMaratonProgramacion y Programador para registrar un equipo
 * que participará en una maratón de programación, junto con sus
 * (hasta 3) integrantes, validando los campos mediante
 * EquipoMaratonProgramacion.validarCampo().
 * @version 1.0/2026
 */
public class EquipoMaratonProgramacionGUI extends JFrame {

    private final JTextField txtNombreEquipo = new JTextField(20);
    private final JTextField txtUniversidad = new JTextField(20);
    private final JTextField txtLenguaje = new JTextField(20);

    private final JTextField txtNombreProgramador = new JTextField(15);
    private final JTextField txtApellidosProgramador = new JTextField(15);

    private final JButton btnAnadirProgramador = new JButton("Añadir programador");
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> listaProgramadores = new JList<>(listModel);

    private final JTextArea areaResultado = new JTextArea(8, 40);

    /* Equipo de la maratón de programación que se construye con los
       datos introducidos por el usuario y se va completando con los
       programadores añadidos */
    private EquipoMaratonProgramacion equipo;

    public EquipoMaratonProgramacionGUI() {
        super("Equipo Maratón de Programación");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(crearPanelEquipo(), BorderLayout.NORTH);
        add(crearPanelProgramador(), BorderLayout.CENTER);
        add(crearPanelResultado(), BorderLayout.SOUTH);

        btnAnadirProgramador.addActionListener(this::accionAnadirProgramador);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelEquipo() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(new TitledBorder("Datos del equipo"));
        panel.add(new JLabel("Nombre del equipo:"));
        panel.add(txtNombreEquipo);
        panel.add(new JLabel("Universidad:"));
        panel.add(txtUniversidad);
        panel.add(new JLabel("Lenguaje de programación:"));
        panel.add(txtLenguaje);
        return panel;
    }

    private JPanel crearPanelProgramador() {
        JPanel contenedor = new JPanel(new BorderLayout(5, 5));
        contenedor.setBorder(new TitledBorder("Integrantes del equipo (máximo 3)"));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 5, 5));
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombreProgramador);
        formulario.add(new JLabel("Apellidos:"));
        formulario.add(txtApellidosProgramador);
        formulario.add(new JLabel());
        formulario.add(btnAnadirProgramador);

        listaProgramadores.setVisibleRowCount(4);
        JScrollPane scroll = new JScrollPane(listaProgramadores);
        scroll.setBorder(new TitledBorder("Programadores añadidos"));

        contenedor.add(formulario, BorderLayout.NORTH);
        contenedor.add(scroll, BorderLayout.CENTER);
        return contenedor;
    }

    private JPanel crearPanelResultado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Resumen del equipo"));
        areaResultado.setEditable(false);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);
        return panel;
    }

    /**
     * Acción asociada al botón "Añadir programador". Crea el equipo
     * (si todavía no existe) en el primer click, valida los campos
     * nombre y apellidos mediante
     * EquipoMaratonProgramacion.validarCampo() y, si son válidos,
     * crea un Programador y lo añade al equipo mediante
     * equipo.anadir(). Cualquier excepción generada (campo inválido
     * o equipo completo) se muestra en un JOptionPane, igual que
     * haría la versión de consola del ejercicio.
     */
    private void accionAnadirProgramador(ActionEvent evento) {
        try {
            if (equipo == null) {
                String nombreEquipo = txtNombreEquipo.getText().trim();
                String universidad = txtUniversidad.getText().trim();
                String lenguaje = txtLenguaje.getText().trim();
                if (nombreEquipo.isEmpty() || universidad.isEmpty() || lenguaje.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Debe completar los datos del equipo antes de añadir programadores.",
                        "Datos incompletos", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                equipo = new EquipoMaratonProgramacion(nombreEquipo, universidad, lenguaje);
            }

            String nombreProgramador = txtNombreProgramador.getText().trim();
            String apellidosProgramador = txtApellidosProgramador.getText().trim();

            EquipoMaratonProgramacion.validarCampo(nombreProgramador);
            EquipoMaratonProgramacion.validarCampo(apellidosProgramador);

            Programador programador = new Programador(nombreProgramador, apellidosProgramador);
            equipo.anadir(programador);

            listModel.addElement((listModel.size() + 1) + ". " + nombreProgramador
                + " " + apellidosProgramador);

            txtNombreProgramador.setText("");
            txtApellidosProgramador.setText("");

            if (equipo.existeNivel()) {
                mostrarResumenEquipo();
                btnAnadirProgramador.setEnabled(false);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Error de validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarResumenEquipo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Equipo: ").append(equipo.nombreEquipo).append('\n');
        sb.append("Universidad: ").append(equipo.universidad).append('\n');
        sb.append("Lenguaje de programación: ").append(equipo.lenguajeProgramacion).append('\n');
        sb.append("Integrantes (").append(equipo.tamanoEquipo).append("):\n");
        for (int i = 0; i < equipo.tamanoEquipo; i++) {
            Programador p = equipo.programadores[i];
            sb.append("  - ").append(p.nombre).append(' ').append(p.apellidos).append('\n');
        }
        areaResultado.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EquipoMaratonProgramacionGUI gui = new EquipoMaratonProgramacionGUI();
            gui.setVisible(true);
        });
    }
}
