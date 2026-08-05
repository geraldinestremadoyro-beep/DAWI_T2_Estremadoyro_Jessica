package com.cibertec.dawit2.controllers;

import com.cibertec.dawit2.models.Docente;
import com.cibertec.dawit2.models.DocenteRequest;
import com.cibertec.dawit2.services.IDocenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/docentes") //Ruta definida en el contrato OpenAPI
@RequiredArgsConstructor
@Tag(name = "Docentes", description = "Operaciones relacionadas con docentes")
public class DocenteController {

    private final IDocenteService iDocenteService;

    // ---------------------------------------------------------------------
    // Pregunta 02: registrar y actualizar
    // ---------------------------------------------------------------------

    @PostMapping
    @Operation(operationId = "registrarDocente", summary = "Registrar un nuevo docente",
            description = "Registra un nuevo docente. El identificador se genera automaticamente en MySQL.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Docente registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos"),
            @ApiResponse(responseCode = "409", description = "El correo ya esta registrado")
    })
    public ResponseEntity<Docente> registrarDocente(@RequestBody @Valid DocenteRequest docenteRequest) {
        Docente registrado = iDocenteService.registrar(docenteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(registrado);
    }

    @PutMapping("/{id}")
    @Operation(operationId = "actualizarDocente", summary = "Actualizar un docente",
            description = "Actualiza los datos de un docente existente a partir de su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Docente actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado"),
            @ApiResponse(responseCode = "409", description = "El correo ya esta registrado")
    })
    public ResponseEntity<Docente> actualizarDocente(
            @Parameter(description = "Identificador del docente", example = "1") @PathVariable Long id,
            @RequestBody @Valid DocenteRequest docenteRequest) {
        return ResponseEntity.ok(iDocenteService.actualizar(id, docenteRequest));
    }

    // ---------------------------------------------------------------------
    // Pregunta 03: consultar y eliminar
    // ---------------------------------------------------------------------

    @GetMapping
    @Operation(operationId = "obtenerDocentes", summary = "Obtener todos los docentes",
            description = "Obtiene el listado completo de docentes registrados.")
    @ApiResponse(responseCode = "200", description = "Lista de docentes")
    public ResponseEntity<List<Docente>> obtenerDocentes() {
        return ResponseEntity.ok(iDocenteService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(operationId = "obtenerDocentePorId", summary = "Obtener un docente por ID",
            description = "Obtiene un docente a partir de su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Docente encontrado"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado")
    })
    public ResponseEntity<Docente> obtenerDocentePorId(
            @Parameter(description = "Identificador del docente", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(iDocenteService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "eliminarDocente", summary = "Eliminar un docente",
            description = "Elimina un docente a partir de su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Docente eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado")
    })
    public ResponseEntity<Void> eliminarDocente(
            @Parameter(description = "Identificador del docente", example = "1") @PathVariable Long id) {
        iDocenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------------------------------------------------------------
    // Pregunta 03: busqueda con Spring Data JPA (Query Methods y JPQL)
    // ---------------------------------------------------------------------

    @GetMapping("/especialidad/{especialidad}")
    @Operation(operationId = "buscarDocentesPorEspecialidad", summary = "Buscar docentes por especialidad",
            description = "Busqueda implementada con un Query Method de Spring Data JPA "
                    + "(findByEspecialidadContainingIgnoreCase).")
    @ApiResponse(responseCode = "200", description = "Lista de docentes de la especialidad")
    public ResponseEntity<List<Docente>> buscarDocentesPorEspecialidad(
            @Parameter(description = "Especialidad o parte de ella", example = "Software")
            @PathVariable String especialidad) {
        return ResponseEntity.ok(iDocenteService.buscarPorEspecialidad(especialidad));
    }

    @GetMapping("/buscar")
    @Operation(operationId = "buscarDocentes", summary = "Buscar docentes por nombres o apellidos",
            description = "Busqueda implementada con una consulta JPQL declarada con @Query en el repositorio.")
    @ApiResponse(responseCode = "200", description = "Lista de docentes que coinciden con la busqueda")
    public ResponseEntity<List<Docente>> buscarDocentes(
            @Parameter(description = "Texto a buscar en nombres o apellidos", example = "perez")
            @RequestParam String texto) {
        return ResponseEntity.ok(iDocenteService.buscarPorNombreOApellido(texto));
    }
}
