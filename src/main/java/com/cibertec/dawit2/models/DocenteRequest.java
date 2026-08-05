package com.cibertec.dawit2.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

//Modelo de entrada (schema "DocenteRequest" del contrato OpenAPI).
//No incluye el id porque este se genera automaticamente en MySQL.
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "DocenteRequest", description = "Datos necesarios para registrar o actualizar un docente")
public class DocenteRequest {

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    @Schema(description = "Nombres del docente", example = "Juan Carlos", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    @Schema(description = "Apellidos del docente", example = "Perez Gomez", requiredMode = Schema.RequiredMode.REQUIRED)
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe tener un formato valido")
    @Size(max = 100, message = "El correo no debe exceder 100 caracteres")
    @Schema(description = "Correo institucional del docente", example = "juan.perez@universidad.edu.pe",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String correo;

    //El contrato no lo marca como obligatorio: se valida el formato solo si se envia
    @Pattern(regexp = "^[0-9]{9}$", message = "El telefono debe tener 9 digitos")
    @Schema(description = "Telefono celular de 9 digitos", example = "987654321")
    private String telefono;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 100, message = "La especialidad no debe exceder 100 caracteres")
    @Schema(description = "Especialidad que dicta el docente", example = "Ingenieria de Software",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String especialidad;

    //El contrato no lo marca como obligatorio: se valida la fecha solo si se envia
    @PastOrPresent(message = "La fecha de ingreso no puede ser futura")
    @Schema(description = "Fecha de ingreso a la institucion", example = "2024-03-01")
    private LocalDate fechaIngreso;
}
