package com.cibertec.dawit2.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@Entity //Le indica a JPA que esta clase es una entidad de la base de datos
@Table(name = "docente") //Nombre de la tabla en MySQL
@NoArgsConstructor
@AllArgsConstructor
public class DocenteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //El id lo genera MySQL con AUTO_INCREMENT
    private Long id;

    @Column(name = "nombres", nullable = false, length = 100)
    private String nombres;

    @Column(name = "apellidos", nullable = false, length = 100)
    private String apellidos;

    @Column(name = "correo", nullable = false, length = 100, unique = true)
    private String correo;

    //Segun el contrato OpenAPI el telefono no es obligatorio
    @Column(name = "telefono", length = 9)
    private String telefono;

    @Column(name = "especialidad", nullable = false, length = 100)
    private String especialidad;

    //Segun el contrato OpenAPI la fecha de ingreso no es obligatoria
    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;
}
