package com.cibertec.dawit2.exceptions;

//Se lanza cuando el docente solicitado no existe en la base de datos -> HTTP 404
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
