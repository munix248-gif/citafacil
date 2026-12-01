package mx.itesi.citafacil.modelo;

import java.time.LocalDate;

public class Paciente {
    private int id;
    private String nombre;
    private String telefono;
    private LocalDate fechaNacimiento;

    public Paciente(int id, String nombre, String telefono, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }

    @Override
    public String toString() {
        return nombre;
    }
}
