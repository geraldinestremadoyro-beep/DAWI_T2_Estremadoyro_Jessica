package com.cibertec.dawit2.services;

import com.cibertec.dawit2.models.Docente;
import com.cibertec.dawit2.models.DocenteRequest;

import java.util.List;

public interface IDocenteService {

    //Pregunta 02: registrar y actualizar
    Docente registrar(DocenteRequest docenteRequest);
    Docente actualizar(Long id, DocenteRequest docenteRequest);

    //Pregunta 03: consultar y eliminar
    List<Docente> listarTodos();
    Docente obtenerPorId(Long id);
    void eliminar(Long id);
    List<Docente> buscarPorEspecialidad(String especialidad);
    List<Docente> buscarPorNombreOApellido(String texto);
}
