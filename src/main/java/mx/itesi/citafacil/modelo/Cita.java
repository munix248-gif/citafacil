package mx.itesi.citafacil.modelo;

import java.time.LocalDateTime;

public class Cita {
    public static final int DURACION_MINUTOS = 30;

    private int id;
    private Paciente paciente;
    private LocalDateTime inicio;
    private String motivo;

    public Cita(int id, Paciente paciente, LocalDateTime inicio, String motivo) {
        this.id = id;
        this.paciente = paciente;
        this.inicio = inicio;
        this.motivo = motivo;
    }

    public LocalDateTime getFin() {
        return inicio.plusMinutes(DURACION_MINUTOS);
    }

    /** Dos citas se empalman si una empieza antes de que termine la otra. */
    public boolean seEmpalmaCon(LocalDateTime otroInicio) {
        LocalDateTime otroFin = otroInicio.plusMinutes(DURACION_MINUTOS);
        return inicio.isBefore(otroFin) && otroInicio.isBefore(getFin());
    }

    public int getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public LocalDateTime getInicio() { return inicio; }
    public String getMotivo() { return motivo; }
}
