package com.taller.produccion2.tallerproducciongenre.exceptions;

public class NameAlreadyExistException extends BadRequestException {
    public NameAlreadyExistException() {
        super("El nombre ya existe");
    }
}
