-- Esquema de la base de datos de CitaFácil (MySQL 8)
CREATE DATABASE IF NOT EXISTS citafacil CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE citafacil;

CREATE TABLE pacientes (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(120) NOT NULL,
  telefono VARCHAR(20),
  fecha_nacimiento DATE
);

CREATE TABLE citas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  paciente_id INT NOT NULL,
  inicio DATETIME NOT NULL,
  motivo VARCHAR(200) NOT NULL,
  FOREIGN KEY (paciente_id) REFERENCES pacientes(id),
  INDEX ix_citas_inicio (inicio)
);

INSERT INTO pacientes (nombre, telefono) VALUES
('Paciente de ejemplo 1', '4620000001'),
('Paciente de ejemplo 2', '4620000002');
