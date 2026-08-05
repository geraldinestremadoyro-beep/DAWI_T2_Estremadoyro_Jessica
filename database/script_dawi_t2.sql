
-- Pregunta 01: creacion de la base de datos
DROP DATABASE IF EXISTS dawi_t2;
CREATE DATABASE dawi_t2
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE dawi_t2;

CREATE TABLE IF NOT EXISTS docente (
    id            BIGINT       NOT NULL AUTO_INCREMENT,  
    nombres       VARCHAR(100) NOT NULL,
    apellidos     VARCHAR(100) NOT NULL,
    correo        VARCHAR(100) NOT NULL,
    telefono      VARCHAR(9)   NULL,                     
    especialidad  VARCHAR(100) NOT NULL,
    fecha_ingreso DATE         NULL,                     
    PRIMARY KEY (id),
    CONSTRAINT uk_docente_correo UNIQUE (correo)
);

-- Datos de prueba 
INSERT INTO docente (nombres, apellidos, correo, telefono, especialidad, fecha_ingreso) VALUES
('Juan Carlos', 'Perez Gomez',  'juan.perez@universidad.edu.pe',   '987654321', 'Ingenieria de Software',         '2024-03-01'),
('Ana Maria',   'Rojas Quispe', 'ana.rojas@universidad.edu.pe',    '912345678', 'Desarrollo de Aplicaciones Web', '2022-03-15'),
('Carlos',      'Ramirez Soto', 'carlos.ramirez@universidad.edu.pe','999888777', 'Base de Datos',                 '2021-08-01'),
('Lucia',       'Torres Vega',  'lucia.torres@universidad.edu.pe', '955443322', 'Redes y Comunicaciones',         '2023-01-10');


SELECT * FROM docente;
