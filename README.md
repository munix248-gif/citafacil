# CitaFácil

Aplicación de escritorio para la recepción de un consultorio: registro de pacientes, agenda de citas sin empalmes y agenda diaria en PDF. Proyecto académico de Programación Orientada a Objetos (ITESI, 2025).

![Ventana principal de CitaFácil](docs/captura.webp)

## Funciones

- Registro de pacientes.
- Agenda de citas de 30 minutos; el sistema **impide guardar citas que se empalman**.
- Vista de la agenda del día.
- Exportación de la agenda a PDF para imprimirla.

## Tecnologías

Java 17 · Swing · JDBC · MySQL 8 · Apache PDFBox · Maven

## Estructura

```
src/main/java/mx/itesi/citafacil/
├── Main.java
├── modelo/   # Paciente, Cita (regla de empalme)
├── datos/    # Conexion, PacienteDAO, CitaDAO, ReportePDF
└── vista/    # VentanaPrincipal (Swing)
sql/esquema.sql
```

## Ejecución

```bash
mysql -u root -p < sql/esquema.sql
set CITAFACIL_DB_USER=citafacil
set CITAFACIL_DB_PASSWORD=tu_clave
mvn compile exec:java
```

## Lo que aprendí

- Separar el modelo, el acceso a datos (patrón DAO) y la interfaz.
- Usar `PreparedStatement` para evitar inyección SQL.
- Validar reglas de negocio (empalme de horarios) antes de escribir en la base de datos.

## Autor

Carlos Muñiz · [Portafolio](https://munix248-gif.github.io/portafolio/)
