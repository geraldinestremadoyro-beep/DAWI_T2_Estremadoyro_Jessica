package com.cibertec.dawit2.services.implementation;

import com.cibertec.dawit2.entities.DocenteEntity;
import com.cibertec.dawit2.exceptions.CorreoDuplicadoException;
import com.cibertec.dawit2.exceptions.RecursoNoEncontradoException;
import com.cibertec.dawit2.models.Docente;
import com.cibertec.dawit2.models.DocenteRequest;
import com.cibertec.dawit2.repositories.IDocenteRepository;
import com.cibertec.dawit2.services.IDocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteService implements IDocenteService { //Controller - Service - Repository | Model - Conversion - Entity

    private final IDocenteRepository iDocenteRepository;
    private final ObjectMapper objectMapper; //Convierte Model <-> Entity

    @Override
    @Transactional
    public Docente registrar(DocenteRequest docenteRequest) {
        if (iDocenteRepository.existsByCorreo(docenteRequest.getCorreo())) {
            throw new CorreoDuplicadoException("El correo " + docenteRequest.getCorreo() + " ya esta registrado");
        }
        //El id no viaja en el request: lo genera MySQL con AUTO_INCREMENT
        DocenteEntity docenteEntity = objectMapper.convertValue(docenteRequest, DocenteEntity.class);
        return objectMapper.convertValue(iDocenteRepository.save(docenteEntity), Docente.class);
    }

    @Override
    @Transactional
    public Docente actualizar(Long id, DocenteRequest docenteRequest) {
        DocenteEntity docenteEntity = iDocenteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el docente con id " + id));

        if (iDocenteRepository.existsByCorreoAndIdNot(docenteRequest.getCorreo(), id)) {
            throw new CorreoDuplicadoException("El correo " + docenteRequest.getCorreo() + " ya esta registrado");
        }

        docenteEntity.setNombres(docenteRequest.getNombres());
        docenteEntity.setApellidos(docenteRequest.getApellidos());
        docenteEntity.setCorreo(docenteRequest.getCorreo());
        docenteEntity.setTelefono(docenteRequest.getTelefono());
        docenteEntity.setEspecialidad(docenteRequest.getEspecialidad());
        docenteEntity.setFechaIngreso(docenteRequest.getFechaIngreso());

        return objectMapper.convertValue(iDocenteRepository.save(docenteEntity), Docente.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Docente> listarTodos() {
        return objectMapper.convertValue(iDocenteRepository.findAll(), new TypeReference<List<Docente>>() {
        });
    }

    @Override
    @Transactional(readOnly = true)
    public Docente obtenerPorId(Long id) {
        DocenteEntity docenteEntity = iDocenteRepository.findById(id) // findById -> where id = ?
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el docente con id " + id));
        return objectMapper.convertValue(docenteEntity, Docente.class);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!iDocenteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe el docente con id " + id);
        }
        iDocenteRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Docente> buscarPorEspecialidad(String especialidad) {
        //Query Method de Spring Data JPA
        return objectMapper.convertValue(
                iDocenteRepository.findByEspecialidadContainingIgnoreCase(especialidad),
                new TypeReference<List<Docente>>() {
                });
    }

    @Override
    @Transactional(readOnly = true)
    public List<Docente> buscarPorNombreOApellido(String texto) {
        //Consulta JPQL declarada con @Query en el repositorio
        return objectMapper.convertValue(
                iDocenteRepository.buscarPorNombreOApellido(texto),
                new TypeReference<List<Docente>>() {
                });
    }
}
