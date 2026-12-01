package mx.itesi.citafacil.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import mx.itesi.citafacil.modelo.Cita;
import mx.itesi.citafacil.modelo.Paciente;

public class CitaDAO {

    /** Guarda la cita solo si no se empalma con otra del mismo día. */
    public void agendar(Paciente paciente, LocalDateTime inicio, String motivo) throws SQLException {
        for (Cita existente : citasDelDia(inicio.toLocalDate())) {
            if (existente.seEmpalmaCon(inicio)) {
                throw new IllegalStateException("El horario se empalma con la cita de "
                        + existente.getPaciente().getNombre() + " a las " + existente.getInicio().toLocalTime());
            }
        }
        String sql = "INSERT INTO citas (paciente_id, inicio, motivo) VALUES (?, ?, ?)";
        try (Connection c = Conexion.obtener(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, paciente.getId());
            ps.setTimestamp(2, Timestamp.valueOf(inicio));
            ps.setString(3, motivo);
            ps.executeUpdate();
        }
    }

    public List<Cita> citasDelDia(LocalDate dia) throws SQLException {
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT c.id, c.inicio, c.motivo, p.id AS pid, p.nombre, p.telefono "
                + "FROM citas c JOIN pacientes p ON p.id = c.paciente_id "
                + "WHERE c.inicio >= ? AND c.inicio < ? ORDER BY c.inicio";
        try (Connection c = Conexion.obtener(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(dia.atStartOfDay()));
            ps.setTimestamp(2, Timestamp.valueOf(dia.plusDays(1).atStartOfDay()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Paciente p = new Paciente(rs.getInt("pid"), rs.getString("nombre"), rs.getString("telefono"), null);
                    citas.add(new Cita(rs.getInt("id"), p, rs.getTimestamp("inicio").toLocalDateTime(),
                            rs.getString("motivo")));
                }
            }
        }
        return citas;
    }
}
