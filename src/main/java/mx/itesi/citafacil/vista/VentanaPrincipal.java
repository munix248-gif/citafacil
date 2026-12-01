package mx.itesi.citafacil.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import mx.itesi.citafacil.datos.CitaDAO;
import mx.itesi.citafacil.datos.PacienteDAO;
import mx.itesi.citafacil.datos.ReportePDF;
import mx.itesi.citafacil.modelo.Cita;
import mx.itesi.citafacil.modelo.Paciente;

public class VentanaPrincipal extends JFrame {
    private final PacienteDAO pacientes = new PacienteDAO();
    private final CitaDAO citas = new CitaDAO();

    private final JComboBox<Paciente> comboPaciente = new JComboBox<>();
    private final JTextField campoFecha = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    private final JTextField campoHora = new JTextField("09:00");
    private final JTextField campoMotivo = new JTextField();
    private final DefaultTableModel modeloAgenda = new DefaultTableModel(new Object[] {"Hora", "Paciente", "Motivo"}, 0);

    public VentanaPrincipal() {
        super("CitaFácil");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        JPanel formulario = new JPanel(new GridLayout(0, 1, 4, 4));
        formulario.setBorder(BorderFactory.createTitledBorder("Nueva cita"));
        formulario.add(new JLabel("Paciente"));
        formulario.add(comboPaciente);
        formulario.add(new JLabel("Fecha (dd/mm/aaaa)"));
        formulario.add(campoFecha);
        formulario.add(new JLabel("Hora (hh:mm)"));
        formulario.add(campoHora);
        formulario.add(new JLabel("Motivo"));
        formulario.add(campoMotivo);

        JButton guardar = new JButton("Guardar");
        JButton nuevoPaciente = new JButton("Nuevo paciente");
        JButton pdf = new JButton("Generar PDF");
        guardar.addActionListener(e -> guardarCita());
        nuevoPaciente.addActionListener(e -> registrarPaciente());
        pdf.addActionListener(e -> generarPdf());
        formulario.add(guardar);
        formulario.add(nuevoPaciente);
        formulario.add(pdf);

        JTable tabla = new JTable(modeloAgenda);
        JPanel agenda = new JPanel(new BorderLayout());
        agenda.setBorder(BorderFactory.createTitledBorder("Agenda del día"));
        agenda.add(new JScrollPane(tabla));

        add(formulario, BorderLayout.WEST);
        add(agenda, BorderLayout.CENTER);

        cargarPacientes();
        cargarAgenda();
    }

    private LocalDate fechaSeleccionada() {
        return LocalDate.parse(campoFecha.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    private void cargarPacientes() {
        try {
            comboPaciente.removeAllItems();
            pacientes.listar().forEach(comboPaciente::addItem);
        } catch (Exception ex) {
            error("No se pudieron cargar los pacientes", ex);
        }
    }

    private void cargarAgenda() {
        try {
            modeloAgenda.setRowCount(0);
            for (Cita c : citas.citasDelDia(fechaSeleccionada())) {
                modeloAgenda.addRow(new Object[] {c.getInicio().toLocalTime(), c.getPaciente().getNombre(), c.getMotivo()});
            }
        } catch (Exception ex) {
            error("No se pudo cargar la agenda", ex);
        }
    }

    private void guardarCita() {
        Paciente p = (Paciente) comboPaciente.getSelectedItem();
        if (p == null || campoMotivo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un paciente y escribe el motivo.");
            return;
        }
        try {
            LocalDateTime inicio = LocalDateTime.of(fechaSeleccionada(), LocalTime.parse(campoHora.getText().trim()));
            citas.agendar(p, inicio, campoMotivo.getText().trim());
            campoMotivo.setText("");
            cargarAgenda();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Horario ocupado", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            error("No se pudo guardar la cita", ex);
        }
    }

    private void registrarPaciente() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre completo del paciente:");
        if (nombre == null || nombre.isBlank()) {
            return;
        }
        String telefono = JOptionPane.showInputDialog(this, "Teléfono:");
        try {
            pacientes.insertar(nombre.trim(), telefono, null);
            cargarPacientes();
        } catch (Exception ex) {
            error("No se pudo registrar al paciente", ex);
        }
    }

    private void generarPdf() {
        try {
            LocalDate dia = fechaSeleccionada();
            List<Cita> lista = citas.citasDelDia(dia);
            File archivo = new ReportePDF().agendaDelDia(dia, lista, new File("agenda-" + dia + ".pdf"));
            JOptionPane.showMessageDialog(this, "Reporte guardado en " + archivo.getAbsolutePath());
        } catch (Exception ex) {
            error("No se pudo generar el PDF", ex);
        }
    }

    private void error(String mensaje, Exception ex) {
        JOptionPane.showMessageDialog(this, mensaje + ":\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
