package mx.itesi.citafacil.datos;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import mx.itesi.citafacil.modelo.Paciente;

public class PacienteDAO {

    public Paciente insertar(String nombre, String telefono, java.time.LocalDate nacimiento) throws SQLException {
        String sql = "INSERT INTO pacientes (nombre, telefono, fecha_nacimiento) VALUES (?, ?, ?)";
        try (Connection c = Conexion.obtener();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setDate(3, nacimiento == null ? null : Date.valueOf(nacimiento));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return new Paciente(rs.getInt(1), nombre, telefono, nacimiento);
            }
        }
    }

    public List<Paciente> listar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, telefono, fecha_nacimiento FROM pacientes ORDER BY nombre";
        try (Connection c = Conexion.obtener();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Date fn = rs.getDate("fecha_nacimiento");
                lista.add(new Paciente(rs.getInt("id"), rs.getString("nombre"), rs.getString("telefono"),
                        fn == null ? null : fn.toLocalDate()));
            }
        }
        return lista;
    }
}
