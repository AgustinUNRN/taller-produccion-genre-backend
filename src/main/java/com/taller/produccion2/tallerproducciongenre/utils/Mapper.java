package com.taller.produccion2.tallerproducciongenre.utils;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.entities.Genre;

@org.mapstruct.Mapper(componentModel = "spring")
public interface Mapper {
    GenreDTO convert(Genre genreDTO);
    Genre convert(GenreDTO genre);
}
