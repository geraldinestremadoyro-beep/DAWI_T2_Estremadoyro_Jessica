package com.cibertec.dawit2.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;

//Modelo de respuesta (schema "Docente" del contrato OpenAPI)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Docente", description = "Datos de un docente registrado en la institucion")
public class Docente {

    @Schema(description = "Identificador generado automaticamente por MySQL", example = "1")
    private Long id;

    @Schema(description = "Nombres del docente", example = "Juan Carlos")
    private String nombres;

    @Schema(description = "Apellidos del docente", example = "Perez Gomez")
    private String apellidos;

    @Schema(description = "Correo institucional del docente", example = "juan.perez@universidad.edu.pe")
    private String correo;

    @Schema(description = "Telefono celular del docente", example = "987654321")
    private String telefono;

    @Schema(description = "Especialidad que dicta el docente", example = "Ingenieria de Software")
    private String especialidad;

    @Schema(description = "Fecha de ingreso a la institucion", example = "2024-03-01")
    private LocalDate fechaIngreso;
}
