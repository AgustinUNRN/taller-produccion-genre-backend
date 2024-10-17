package com.taller.produccion2.tallerproducciongenre.exceptions;

public class GenreNotFoundException extends BadRequestException {
    public GenreNotFoundException() {
        super("El genero no se encuentra");
    }
}
