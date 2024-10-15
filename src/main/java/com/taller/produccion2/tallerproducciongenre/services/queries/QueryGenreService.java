package com.taller.produccion2.tallerproducciongenre.services.queries;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;

import java.util.List;

public interface QueryGenreService {
    List<GenreDTO> findAll();
}
