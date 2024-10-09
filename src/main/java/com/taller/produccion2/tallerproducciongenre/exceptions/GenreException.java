package com.taller.produccion2.tallerproducciongenre.exceptions;

import com.taller.produccion2.tallerproducciongenre.exceptions.BadRequestException;

public class GenreException extends BadRequestException {
    public GenreException(String message) {
        super(message);
    }

}
