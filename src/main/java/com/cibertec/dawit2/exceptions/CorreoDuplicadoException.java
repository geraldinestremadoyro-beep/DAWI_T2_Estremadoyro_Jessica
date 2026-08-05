package com.cibertec.dawit2.exceptions;

//Se lanza cuando el correo ya esta registrado por otro docente -> HTTP 409
public class CorreoDuplicadoException extends RuntimeException {

    public CorreoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
